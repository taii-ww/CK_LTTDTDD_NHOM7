package com.ute.cuuhotulanh.data.repository

import com.ute.cuuhotulanh.data.local.IngredientDao
import com.ute.cuuhotulanh.data.local.IngredientEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException

class IngredientRepository(private val ingredientDao: IngredientDao) {
    val allIngredients: Flow<List<IngredientEntity>> = ingredientDao.getAllIngredients()

    suspend fun addIngredient(ingredient: IngredientEntity): Long {
        require(ingredient.quantity.isFinite() && ingredient.quantity > 0) {
            "Số lượng phải lớn hơn 0"
        }
        val normalizedId = IngredientDao.normalizeIngredientId(ingredient.ingredientId)
        val normalizedUnit = IngredientDao.normalizeUnit(ingredient.unit)
        require(normalizedId.isNotBlank()) {
            "Mã nguyên liệu không được để trống"
        }
        require(normalizedUnit.isNotBlank()) {
            "Đơn vị không được để trống"
        }

        val normalizedIngredient = ingredient.copy(
            ingredientId = normalizedId,
            NameVi = ingredient.NameVi.trim(),
            apiName = ingredient.apiName.trim(),
            category = ingredient.category.trim(),
            unit = normalizedUnit
        )

        return withContext(Dispatchers.IO) {
            try {
                val resultId = ingredientDao.addOrIncreaseIngredient(normalizedIngredient)
                if (resultId > 0L) resultId else -1L
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                -1L
            }
        }
    }

    suspend fun updateIngredient(ingredient: IngredientEntity): Int {
        require(ingredient.quantity.isFinite() && ingredient.quantity > 0) {
            "Số lượng phải lớn hơn 0"
        }
        val normalizedId = IngredientDao.normalizeIngredientId(ingredient.ingredientId)
        val normalizedUnit = IngredientDao.normalizeUnit(ingredient.unit)
        require(normalizedId.isNotBlank()) {
            "Mã nguyên liệu không được để trống"
        }
        require(normalizedUnit.isNotBlank()) {
            "Đơn vị không được để trống"
        }
        val normalizedIngredient = ingredient.copy(
            ingredientId = normalizedId,
            NameVi = ingredient.NameVi.trim(),
            apiName = ingredient.apiName.trim(),
            category = ingredient.category.trim(),
            unit = normalizedUnit
        )
        return withContext(Dispatchers.IO) {
            ingredientDao.updateIngredientSafely(normalizedIngredient)
        }
    }

    suspend fun deleteIngredientById(id: Long): Int {
        if (id <= 0L) return 0
        return withContext(Dispatchers.IO) {
            ingredientDao.deleteIngredientById(id)
        }
    }

    suspend fun getIngredientById(id: Long): IngredientEntity? {
        return withContext(Dispatchers.IO) {
            ingredientDao.getIngredientById(id)
        }
    }
}