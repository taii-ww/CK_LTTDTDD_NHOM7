package com.ute.cuuhotulanh.data.repository

import com.ute.cuuhotulanh.data.local.FavoriteRecipeDao
import com.ute.cuuhotulanh.data.local.FavoriteRecipeEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException

class FavoriteRepository(private val favoriteDao: FavoriteRecipeDao) {

    fun getAllFavorites(): Flow<List<FavoriteRecipeEntity>> = favoriteDao.getAllFavorites()

    fun getFavoriteIds(): Flow<Set<Int>> =
        favoriteDao.getAllFavoriteIds().map { ids -> ids.toSet() }

    fun isFavorite(recipeId: Int): Flow<Boolean> {
        if (recipeId <= 0) return flowOf(false)
        return favoriteDao.observeIsFavorite(recipeId)
    }

    suspend fun toggleFavorite(favorite: FavoriteRecipeEntity): Boolean {
        require(favorite.recipeId > 0) {
            "Mã món ăn không hợp lệ"
        }
        return withContext(Dispatchers.IO) {
            try {
                favoriteDao.toggleFavorite(favorite)
            } catch (e: CancellationException) {
                throw e
            }
        }
    }

    suspend fun removeFavorite(recipeId: Int): Int {
        if (recipeId <= 0) return 0
        return withContext(Dispatchers.IO) {
            try {
                favoriteDao.deleteFavoriteById(recipeId)
            } catch (e: CancellationException) {
                throw e
            }
        }
    }
}
