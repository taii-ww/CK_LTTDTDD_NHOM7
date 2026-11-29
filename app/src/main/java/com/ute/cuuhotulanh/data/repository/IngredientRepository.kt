package com.ute.cuuhotulanh.data.repository
import com.ute.cuuhotulanh.data.local.IngredientDao
import com.ute.cuuhotulanh.data.local.IngredientEntity

import kotlinx.coroutines.flow.Flow

class IngredientRepository(private val ingredientDao: IngredientDao) {
    val allIngredients: Flow<List<IngredientEntity>> = ingredientDao.getAllIngredients()
    suspend fun addIngredient(ingredient: IngredientEntity): Long {
        require(ingredient.quantity > 0) {
            "Số lượng phải lớn hơn 0"
        }
        return ingredientDao.addOrIncreaseIngredient(ingredient)
    }
    suspend fun updateIngredient(ingredient: IngredientEntity): Int {
        require(ingredient.quantity > 0) {
            "Số lượng phải lớn hơn 0"
        }
        return ingredientDao.updateIngredient(
            ingredient.copy(updatedAt = System.currentTimeMillis())
        )
    }
    suspend fun deleteIngredient(ingredient: IngredientEntity): Int {
        return ingredientDao.deleteIngredient(ingredient)
    }
    suspend fun getIngredientById(id: Long): IngredientEntity? {
        return ingredientDao.getIngredientById(id)
    }
}