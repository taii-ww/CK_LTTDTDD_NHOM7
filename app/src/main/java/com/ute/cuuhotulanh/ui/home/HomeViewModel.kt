package com.ute.cuuhotulanh.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.data.repository.RecipeRepository
import com.ute.cuuhotulanh.model.Recipe
import com.ute.cuuhotulanh.util.pickSuggestionIngredients
import com.ute.cuuhotulanh.util.asRecipeError
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import com.ute.cuuhotulanh.util.IngredientTranslator
import com.ute.cuuhotulanh.util.Validators

/**
 * Kết quả thao tác thêm một chip nguyên liệu trên Trang chủ (BR-01, BR-02, BR-23, BR-24).
 */
sealed class AddChipResult {
    data class Added(val chip: String) : AddChipResult()
    data class AddedWithWarning(val chip: String, val warning: String) : AddChipResult()
    data class Duplicate(val chip: String, val message: String) : AddChipResult()
    data class LimitReached(val message: String) : AddChipResult()
    data class Invalid(val message: String) : AddChipResult()
}

/**
 * Hành động điều hướng khi bấm nút "Tìm món ăn" trên Trang chủ (F04, BR-05).
 */
sealed class HomeSearchAction {
    data class NavigateToRecipeList(val ingredients: List<String>) : HomeSearchAction()
    data class ShowEmptyWarning(val message: String) : HomeSearchAction()
}

/**
 * ViewModel của màn hình Trang chủ.
 * Giữ danh sách chip nguyên liệu qua thao tác Back và xoay màn hình bằng LiveData (BR-22b, TC-F18-05, TC-F18-06).
 */
sealed class HomeSuggestionState {
    data object Idle : HomeSuggestionState()
    data object Loading : HomeSuggestionState()
    data object Guide : HomeSuggestionState()
    data object Empty : HomeSuggestionState()
    data class Content(val recipes: List<Recipe>) : HomeSuggestionState()
    data class Error(val message: String) : HomeSuggestionState()
}

class HomeViewModel : ViewModel() {

    private val repository by lazy { RecipeRepository() }
    private val _suggestions = MutableLiveData<HomeSuggestionState>(HomeSuggestionState.Idle)
    val suggestions: LiveData<HomeSuggestionState> = _suggestions
    private var suggestionJob: Job? = null
    private var suggestionKey: List<String>? = null

    var suggestionNamesVi: List<String> = emptyList()
        private set

    var suggestionNamesEn: List<String> = emptyList()
        private set

    fun loadSuggestions(ingredients: List<IngredientEntity>, force: Boolean = false) {
        val selected = pickSuggestionIngredients(ingredients)
        suggestionNamesVi = selected.map { it.NameVi }
        val names = selected.map { it.apiName.trim() }
        suggestionNamesEn = names
        val key = names.map { it.lowercase(java.util.Locale.ROOT) }.sorted() + if (ingredients.isEmpty()) listOf("<empty-fridge>") else emptyList()
        if (!force && key == suggestionKey) return
        suggestionKey = key
        suggestionJob?.cancel()
        if (names.isEmpty()) {
            _suggestions.value = if (ingredients.isEmpty()) HomeSuggestionState.Guide else HomeSuggestionState.Empty
            return
        }
        _suggestions.value = HomeSuggestionState.Loading
        suggestionJob = viewModelScope.launch {
            try {
                repository.findRecipes(names, forceRefresh = force, number = 4).fold(
                    onSuccess = { recipes ->
                        _suggestions.value = if (recipes.isEmpty()) HomeSuggestionState.Empty
                        else HomeSuggestionState.Content(recipes)
                    },
                    onFailure = { error ->
                        _suggestions.value = HomeSuggestionState.Error(error.asRecipeError().message.orEmpty())
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _suggestions.value = HomeSuggestionState.Error(e.asRecipeError().message.orEmpty())
            }
        }
    }

    private val _chips = MutableLiveData<List<String>>(emptyList())
    val chips: LiveData<List<String>> = _chips

    /**
     * Validate và thêm chip nguyên liệu mới theo quy tắc BR-01, BR-02, BR-23, BR-24:
     * - Kiểm tra hợp lệ bằng [Validators.validateName] (P1).
     * - Chống trùng lặp dựa trên khóa chuẩn hóa từ [IngredientTranslator.normalize] (P2).
     * - Giới hạn tối đa [MAX_CHIPS] = 15 chip.
     * - Nguyên liệu nằm ngoài từ điển vẫn được thêm kèm cảnh báo nhẹ.
     */
    fun addChip(
        rawInput: String,
        translator: IngredientTranslator? = null
    ): AddChipResult {
        val cleaned = rawInput.trim().replace(MULTI_SPACE_REGEX, " ")

        val validationError = Validators.validateName(cleaned)
        if (validationError != null) {
            return AddChipResult.Invalid(validationError)
        }

        val current = _chips.value.orEmpty()
        val normalizedNew = IngredientTranslator.normalize(cleaned)

        val isDuplicate = current.any { existing ->
            existing.equals(cleaned, ignoreCase = true) ||
                (normalizedNew.isNotEmpty() && IngredientTranslator.normalize(existing) == normalizedNew)
        }
        if (isDuplicate) {
            return AddChipResult.Duplicate(
                chip = cleaned,
                message = "Nguyên liệu \"$cleaned\" đã có trong danh sách"
            )
        }

        if (current.size >= MAX_CHIPS) {
            return AddChipResult.LimitReached(
                message = "Chỉ được thêm tối đa $MAX_CHIPS nguyên liệu"
            )
        }

        _chips.value = current + cleaned

        val isKnownInDictionary = translator == null || translator.translate(cleaned) != null
        return if (isKnownInDictionary) {
            AddChipResult.Added(cleaned)
        } else {
            AddChipResult.AddedWithWarning(
                chip = cleaned,
                warning = "Nguyên liệu \"$cleaned\" chưa có trong từ điển, kết quả tìm kiếm có thể ít chính xác hơn"
            )
        }
    }

    /**
     * Xóa một chip nguyên liệu khỏi danh sách đang chọn (BR-03).
     */
    fun removeChip(chip: String): Boolean {
        val current = _chips.value.orEmpty()
        val updated = current.filterNot { it == chip }
        if (updated.size == current.size) return false
        _chips.value = updated
        return true
    }

    /**
     * Trả về danh sách chip hiện tại.
     */
    fun getCurrentChips(): List<String> = _chips.value.orEmpty()

    /**
     * Xác định hành động cho nút "Tìm món ăn" (F04, BR-05, TC-F04-01..04):
     * - Nếu có 0 chip và tủ lạnh rỗng -> báo thông điệp [EMPTY_SEARCH_WARNING], không chuyển màn.
     * - Ngược lại -> điều hướng sang màn kết quả kèm danh sách chip hiện có.
     */
    fun resolveSearchAction(hasFridgeIngredients: Boolean): HomeSearchAction {
        val current = _chips.value.orEmpty()
        return if (current.isEmpty() && !hasFridgeIngredients) {
            HomeSearchAction.ShowEmptyWarning(EMPTY_SEARCH_WARNING)
        } else {
            HomeSearchAction.NavigateToRecipeList(current)
        }
    }

    companion object {
        const val MAX_CHIPS = 15
        const val EMPTY_SEARCH_WARNING = "Hãy nhập hoặc thêm nguyên liệu vào tủ"
        private val MULTI_SPACE_REGEX = Regex("\\s+")

        /**
         * Định dạng dòng tóm tắt nguyên liệu theo đúng quy tắc BR-05.
         */
        fun formatIngredientsSummary(ingredients: List<String>): String = when {
            ingredients.isEmpty() -> "Với nguyên liệu trong tủ lạnh của bạn"
            ingredients.size <= 3 -> "Với " + ingredients.joinToString(", ")
            else -> "Với " + ingredients.take(3).joinToString(", ") + ",..."
        }
    }
}
