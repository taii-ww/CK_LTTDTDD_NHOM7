package com.ute.cuuhotulanh.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ute.cuuhotulanh.data.local.AppDatabase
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

sealed class DetailState {
    data object Loading : DetailState()
    data class Content(val detail: RecipeDetail) : DetailState()
    data class Error(val message: String) : DetailState()
}

class RecipeDetailViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = RecipeRepository()
    private val mutableState = MutableStateFlow<DetailState>(DetailState.Loading)
    val state = mutableState.asStateFlow()
    private var loadJob: Job? = null
    private var loadingId: Int? = null
    private var loadingSearchNames: List<String> = emptyList()

    fun load(id: Int, searchNames: List<String> = emptyList(), force: Boolean = false) {
        if (!force && loadingSearchNames == searchNames &&
            ((mutableState.value as? DetailState.Content)?.detail?.id == id ||
                (loadJob?.isActive == true && loadingId == id))) return
        loadJob?.cancel()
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
                    mutableState.value = DetailState.Content(dto.toDetail(fridge + searchNames))
                },
                onError = { error -> mutableState.value = DetailState.Error(error.message.orEmpty()) }
            )
        }
    }
}
