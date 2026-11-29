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
            " WHERE id = :id" +
            " LIMIT 1")
    suspend fun getIngredientById(id: Long): IngredientEntity?
    @Query("SELECT * FROM fridge_ingredients" +
        " WHERE ingredient_id = :ingredientId" +
        " AND unit = :unit" + " AND expiry_date = :expiryDate" +
        " LIMIT 1")
    suspend fun getByIngredientUnitAndExpiry(ingredientId: String, unit: String, expiryDate: String): IngredientEntity?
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
            getByIngredientUnitAndExpiry(
                ingredient.ingredientId,
                ingredient.unit,
                ingredient.expiryDate ?: ""
            )
        return if (existingIngredient == null) {
            insertIngredient(ingredient)
        } else {
            val updatedIngredient =
                existingIngredient.copy(
                    quantity = existingIngredient.quantity + ingredient.quantity,
                    note = ingredient.note ?: existingIngredient.note,
                    updatedAt = System.currentTimeMillis()
                )
            updateIngredient(updatedIngredient)
            existingIngredient.id.toLong()
        }
    }
}
