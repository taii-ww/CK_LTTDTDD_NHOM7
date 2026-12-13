package com.ute.cuuhotulanh.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteRecipeDao {

    @Query("SELECT * FROM favorite_recipes ORDER BY saved_at DESC")
    fun getAllFavorites(): Flow<List<FavoriteRecipeEntity>>

    @Query("SELECT recipe_id FROM favorite_recipes ORDER BY saved_at DESC")
    fun getAllFavoriteIds(): Flow<List<Int>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_recipes WHERE recipe_id = :recipeId)")
    suspend fun isFavorite(recipeId: Int): Boolean

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_recipes WHERE recipe_id = :recipeId)")
    fun observeIsFavorite(recipeId: Int): Flow<Boolean>

    @Query("SELECT * FROM favorite_recipes WHERE recipe_id = :recipeId LIMIT 1")
    suspend fun getFavoriteById(recipeId: Int): FavoriteRecipeEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertFavorite(recipe: FavoriteRecipeEntity): Long

    @Query("DELETE FROM favorite_recipes WHERE recipe_id = :recipeId")
    suspend fun deleteFavoriteById(recipeId: Int): Int

    @Transaction
    suspend fun toggleFavorite(recipe: FavoriteRecipeEntity): Boolean {
        return if (isFavorite(recipe.recipeId)) {
            deleteFavoriteById(recipe.recipeId)
            false
        } else {
            val insertedRowId = insertFavorite(
                recipe.copy(savedAt = System.currentTimeMillis())
            )
            insertedRowId != -1L || isFavorite(recipe.recipeId)
        }
    }
}
