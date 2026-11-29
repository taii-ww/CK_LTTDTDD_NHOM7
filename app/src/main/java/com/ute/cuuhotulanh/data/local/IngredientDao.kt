package com.ute.cuuhotulanh.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface IngredientDao {
    @Query("SELECT * FROM fridge_ingredients" +
            " ORDER BY name_vi COLLATE NOCASE ASC")
    fun getAllIngredients(): Flow<List<IngredientEntity>>
    @Query("SELECT * FROM fridge_ingredients" +
            " WHERE ingredient_id = :ingredientId" +
            " LIMIT 1")
    suspend fun getIngredientById(ingredientId: Long): IngredientEntity?
    @Query("SELECT * FROM fridge_ingredients" +
        " WHERE ingredient_id = :ingredientId" +
        " AND unit = :unit" +
        " LIMIT 1")
    suspend fun getByIngredientAndUnit(ingredientId: String, unit: String): IngredientEntity?
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIngredient(ingredient: IngredientEntity): Long
    @Update
    suspend fun updateIngredient(ingredient: IngredientEntity): Int
    @Delete
    suspend fun deleteIngredient(ingredient: IngredientEntity): Int
    @Query("DELETE FROM fridge_ingredients" +
        " WHERE id = :id ")
    suspend fun deleteIngredientById(id: Long): Int
    @Transaction
    suspend fun addOrIncreaseIngredient(ingredient: IngredientEntity): Long {
        val existingIngredient =
            getByIngredientAndUnit(
                ingredient.ingredientId,
                ingredient.unit
            )
        return if (existingIngredient == null) {
            insertIngredient(ingredient)
        } else {
            val updatedIngredient =
                existingIngredient.copy(
                    quantity = existingIngredient.quantity + ingredient.quantity,
                    expiryDate = ingredient.expiryDate ?: existingIngredient.expiryDate,
                    note = ingredient.note ?: existingIngredient.note,
                    updatedAt = System.currentTimeMillis()
                )
            updateIngredient(updatedIngredient)
            existingIngredient.id.toLong()
        }
    }
}
