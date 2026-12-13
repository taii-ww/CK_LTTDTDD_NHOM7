package com.ute.cuuhotulanh.data.repository

import com.ute.cuuhotulanh.data.mapper.toRecipe
import com.ute.cuuhotulanh.model.Recipe
import java.util.Locale
import com.ute.cuuhotulanh.data.remote.RetrofitClient
import com.ute.cuuhotulanh.data.remote.SpoonacularApi
import com.ute.cuuhotulanh.data.remote.dto.RecipeDto
import com.ute.cuuhotulanh.data.remote.safeApiCall

/**
 * Nguồn dữ liệu món ăn từ Spoonacular.
 * Mọi hàm trả Result: thành công -> dữ liệu; thất bại -> RecipeError (Network / Quota / Other).
 * findRecipes trả model và lưu kết quả theo nguyên liệu.
 */
class RecipeRepository(
    private val api: SpoonacularApi = RetrofitClient.api
) {
    companion object {
        // Lưu kết quả trong process để tiết kiệm quota.
        private val recipeCache = mutableMapOf<Pair<List<String>, Int>, List<Recipe>>()
        // Tiết kiệm quota Free 50 điểm/ngày.
        private val detailCache = mutableMapOf<Int, RecipeDto>()
    }

    suspend fun findRecipes(
        ingredients: List<String>,
        forceRefresh: Boolean = false,
        number: Int = 10
    ): Result<List<Recipe>> {
        val normalized = ingredients.map { it.trim().lowercase(Locale.ROOT) }
            .filter { it.isNotEmpty() }.distinct().sorted()
        require(number > 0)
        val key = normalized to number
        if (normalized.isEmpty()) return Result.success(emptyList())
        if (!forceRefresh) {
            synchronized(recipeCache) { recipeCache[key] }?.let { return Result.success(it) }
        }
        return searchRecipeDtos(normalized, number).map { list -> list.map { it.toRecipe() } }
            .onSuccess { recipes ->
                synchronized(recipeCache) {
                    if (recipes.isNotEmpty()) recipeCache[key] = recipes else recipeCache.remove(key)
                }
            }
    }

    /** Tìm món theo danh sách nguyên liệu TIẾNG ANH (vd listOf("egg","tomato")). */
    suspend fun searchRecipeDtos(
        ingredients: List<String>,
        number: Int = 10
    ): Result<List<RecipeDto>> {
        val query = ingredients.map { it.trim() }.filter { it.isNotEmpty() }.joinToString(",")
        if (query.isEmpty()) return Result.success(emptyList()) // không tốn quota
        return safeApiCall {
            api.complexSearch(includeIngredients = query, number = number).results.orEmpty()
        }
    }

    /** Chi tiết 1 món (cho màn Chi tiết). */
    suspend fun getRecipeDetailDto(id: Int, forceRefresh: Boolean = false): Result<RecipeDto> {
        if (!forceRefresh) {
            synchronized(detailCache) { detailCache[id] }?.let { return Result.success(it) }
        }
        return safeApiCall { api.getRecipeInformation(id) }
            .onSuccess { detail -> synchronized(detailCache) { detailCache[id] = detail } }
    }
}
