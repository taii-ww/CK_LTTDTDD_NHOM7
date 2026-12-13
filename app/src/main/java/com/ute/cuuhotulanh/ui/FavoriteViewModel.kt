package com.ute.cuuhotulanh.ui

import android.app.Application
import com.ute.cuuhotulanh.R
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ute.cuuhotulanh.data.local.AppDatabase
import com.ute.cuuhotulanh.data.local.FavoriteRecipeEntity
import com.ute.cuuhotulanh.data.mapper.toFavoriteEntity
import com.ute.cuuhotulanh.data.repository.FavoriteRepository
import com.ute.cuuhotulanh.model.Recipe
import com.ute.cuuhotulanh.model.RecipeDetail
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed class FavoritesUiState {
    data object Loading : FavoritesUiState()
    data class Content(val favorites: List<FavoriteRecipeEntity>) : FavoritesUiState()
    data object Empty : FavoritesUiState()
    data class Error(val message: String) : FavoritesUiState()
}

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: FavoriteRepository = FavoriteRepository(
        AppDatabase.getDatabase(application).favoriteRecipeDao()
    )

    private val _errorMessage = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val errorMessage: SharedFlow<String> = _errorMessage.asSharedFlow()

    private val _favoritesUiState = MutableStateFlow<FavoritesUiState>(FavoritesUiState.Loading)
    val favoritesUiState: StateFlow<FavoritesUiState> = _favoritesUiState.asStateFlow()

    private var favoritesObserveJob: Job? = null

    init {
        retryFavorites()
    }

    fun retryFavorites() {
        favoritesObserveJob?.cancel()
        _favoritesUiState.value = FavoritesUiState.Loading
        favoritesObserveJob = viewModelScope.launch {
            repository.getAllFavorites()
                .catch { e ->
                    if (e is CancellationException) throw e
                    _favoritesUiState.value = FavoritesUiState.Error(
                        e.message ?: getApplication<Application>().getString(R.string.favorite_error_title)
                    )
                }
                .collect { list ->
                    _favoritesUiState.value = if (list.isEmpty()) {
                        FavoritesUiState.Empty
                    } else {
                        FavoritesUiState.Content(list)
                    }
                }
        }
    }

    val favorites: StateFlow<List<FavoriteRecipeEntity>> = repository.getAllFavorites()
        .catch { e ->
            if (e is CancellationException) throw e
            _errorMessage.tryEmit(e.message ?: getApplication<Application>().getString(R.string.favorite_error_title))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    val favoriteIds: StateFlow<Set<Int>> = repository.getFavoriteIds()
        .catch { e ->
            if (e is CancellationException) throw e
            _errorMessage.tryEmit(e.message ?: getApplication<Application>().getString(R.string.favorite_status_load_error))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptySet()
        )

    fun isFavorite(recipeId: Int): Flow<Boolean> = repository.isFavorite(recipeId)

    fun toggleFavorite(recipe: Recipe) {
        toggleEntity(recipe.toFavoriteEntity())
    }

    fun toggleFavorite(detail: RecipeDetail) {
        toggleEntity(detail.toFavoriteEntity())
    }

    fun removeFavorite(recipeId: Int) {
        viewModelScope.launch {
            try {
                val removedRows = repository.removeFavorite(recipeId)
                if (removedRows <= 0) {
                    _errorMessage.emit(getApplication<Application>().getString(R.string.favorite_remove_missing))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _errorMessage.emit(e.message ?: getApplication<Application>().getString(R.string.favorite_remove_error))
            }
        }
    }

    private fun toggleEntity(entity: FavoriteRecipeEntity) {
        viewModelScope.launch {
            try {
                repository.toggleFavorite(entity)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _errorMessage.emit(e.message ?: getApplication<Application>().getString(R.string.favorite_update_error))
            }
        }
    }
}
