package com.ute.cuuhotulanh.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ute.cuuhotulanh.data.repository.RecipeRepository
import com.ute.cuuhotulanh.model.Recipe
import com.ute.cuuhotulanh.util.IngredientDictionaryProvider
import com.ute.cuuhotulanh.util.asRecipeError
import com.ute.cuuhotulanh.util.foldResult
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class RecipeListState {
    data object Loading : RecipeListState()
    data class Content(val recipes: List<Recipe>) : RecipeListState()
    data object Empty : RecipeListState()
    data class Error(val message: String) : RecipeListState()
}

class RecipeListViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = RecipeRepository()
    private val mutableState = MutableStateFlow<RecipeListState>(RecipeListState.Loading)
    val state: StateFlow<RecipeListState> = mutableState.asStateFlow()
    var recipes: List<Recipe> = emptyList()
        private set
    private var started = false
    private var loadJob: Job? = null

    fun load(vietnameseNames: List<String>, force: Boolean = false) {
        if (started && !force) return
        started = true
        loadJob?.cancel()
        if (vietnameseNames.isEmpty()) {
            recipes = emptyList()
            mutableState.value = RecipeListState.Empty
            return
        }
        mutableState.value = RecipeListState.Loading
        loadJob = viewModelScope.launch {
            try {
                val names = vietnameseNames.map { IngredientDictionaryProvider.toApiName(getApplication(), it) }
                repository.findRecipes(names, forceRefresh = force).foldResult(
                    onSuccess = { result ->
                        recipes = result
                        mutableState.value = if (result.isEmpty()) RecipeListState.Empty
                        else RecipeListState.Content(result)
                    },
                    onError = { error ->
                        mutableState.value = RecipeListState.Error(error.message.orEmpty())
                    }
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                mutableState.value = RecipeListState.Error(e.asRecipeError().message.orEmpty())
            }
        }
    }
}
