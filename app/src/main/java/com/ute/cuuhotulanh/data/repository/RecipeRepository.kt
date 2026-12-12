package com.ute.cuuhotulanh.data.repository

import com.ute.cuuhotulanh.data.remote.RetrofitClient
import com.ute.cuuhotulanh.data.remote.SpoonacularApi
import com.ute.cuuhotulanh.data.remote.dto.RecipeDto
import com.ute.cuuhotulanh.data.remote.safeApiCall

/**
 * Nguồn dữ liệu món ăn từ Spoonacular.
 * Mọi hàm trả Result: thành công -> dữ liệu; thất bại -> RecipeError (Network / Quota / Other).
 * Bản hiện tại trả DTO; hàm findRecipes(): Result<List<Recipe>> nằm trong _SAU_KHOA
 * (thêm sau khi Khoa push model Recipe).
 */
class RecipeRepository(
    private val api: SpoonacularApi = RetrofitClient.api
) {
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
    suspend fun getRecipeDetailDto(id: Int): Result<RecipeDto> =
        safeApiCall { api.getRecipeInformation(id) }
}
