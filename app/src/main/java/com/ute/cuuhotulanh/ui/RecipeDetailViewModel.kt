package com.ute.cuuhotulanh.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ute.cuuhotulanh.BuildConfig
import com.ute.cuuhotulanh.data.local.AppDatabase
import com.ute.cuuhotulanh.data.repository.RecipeTranslationRepository
import com.ute.cuuhotulanh.util.TranslatedRecipe
import com.ute.cuuhotulanh.data.mapper.toDetail
import com.ute.cuuhotulanh.data.repository.IngredientRepository
import com.ute.cuuhotulanh.data.repository.RecipeRepository
import com.ute.cuuhotulanh.model.RecipeDetail
import com.ute.cuuhotulanh.util.foldResult
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

sealed class TranslationState {
    data object Idle : TranslationState()
    data object Translating : TranslationState()
    data class Done(val translated: TranslatedRecipe) : TranslationState()
    data object Failed : TranslationState()
}

sealed class DetailState {
    data object Loading : DetailState()
    data class Content(
        val detail: RecipeDetail,
        val translation: TranslationState = TranslationState.Idle,
        val displayedTranslation: TranslatedRecipe? = null
    ) : DetailState()
    data class Error(val message: String) : DetailState()
}

class RecipeDetailViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = RecipeRepository()
    private val translationRepository = RecipeTranslationRepository()
    private val mutableState = MutableStateFlow<DetailState>(DetailState.Loading)
    val state = mutableState.asStateFlow()
    private var loadJob: Job? = null
    private var translationJob: Job? = null
    private var loadingId: Int? = null
    private var loadingSearchNames: List<String> = emptyList()

    fun load(id: Int, searchNames: List<String> = emptyList(), force: Boolean = false) {
        if (!force && loadingSearchNames == searchNames &&
            ((mutableState.value as? DetailState.Content)?.detail?.id == id ||
                (loadJob?.isActive == true && loadingId == id))) return
        loadJob?.cancel()
        translationJob?.cancel()
        loadingId = id
        loadingSearchNames = searchNames.toList()
        mutableState.value = DetailState.Loading
        loadJob = viewModelScope.launch {
            repository.getRecipeDetailDto(id, force).foldResult(
                onSuccess = { dto ->
                    val fridge = try {
                        val dao = AppDatabase.getDatabase(getApplication()).ingredientDao()
                        IngredientRepository(dao).allIngredients.first().map { it.apiName }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        emptyList()
                    }
                    val detail = dto.toDetail(fridge + searchNames)
                    val cached = if (BuildConfig.GEMINI_KEY.isNotBlank()) translationRepository.cached(id) else null
                    val content = DetailState.Content(detail,
                        if (cached != null) TranslationState.Done(cached) else TranslationState.Idle,
                        cached)
                    mutableState.value = content
                    if (BuildConfig.GEMINI_KEY.isNotBlank() && cached == null) startTranslation(content, force = false)
                },
                onError = { error -> mutableState.value = DetailState.Error(error.message.orEmpty()) }
            )
        }
    }

    fun retranslate() {
        val content = mutableState.value as? DetailState.Content ?: return
        if (BuildConfig.GEMINI_KEY.isBlank() || content.translation is TranslationState.Translating) return
        startTranslation(content, force = true)
    }

    private fun startTranslation(content: DetailState.Content, force: Boolean) {
        translationJob?.cancel()
        mutableState.value = content.copy(translation = TranslationState.Translating)
        translationJob = viewModelScope.launch {
            val detail = content.detail
            val ingredients = (detail.haveIngredients + detail.missingIngredients).distinct()
            val result = translationRepository.translate(detail.id, detail.name, detail.description, ingredients, detail.steps, force)
            mutableState.value = result.fold(
                onSuccess = { content.copy(translation = TranslationState.Done(it), displayedTranslation = it) },
                onFailure = { content.copy(translation = TranslationState.Failed) }
            )
        }
    }
}
