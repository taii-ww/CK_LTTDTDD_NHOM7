package com.ute.cuuhotulanh.data.remote

import com.ute.cuuhotulanh.data.remote.dto.RecipeDto
import com.ute.cuuhotulanh.data.remote.dto.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/** Các endpoint Spoonacular dùng trong app. API key do RetrofitClient tự thêm vào header. */
interface SpoonacularApi {

    /**
     * PHƯƠNG ÁN CHÍNH (1 lần gọi): tìm món theo nguyên liệu + đủ thông tin.
     * - includeIngredients: "egg,tomato"
     * - fillIngredients: trả used/missed ingredients
     * - addRecipeInformation: trả readyInMinutes, servings, analyzedInstructions...
     * - sort: max-used-ingredients = ưu tiên dùng nhiều nguyên liệu đã nhập nhất (đặt null nếu API từ chối giá trị này)
     */
    @GET("recipes/complexSearch")
    suspend fun complexSearch(
        @Query("includeIngredients") includeIngredients: String,
        @Query("fillIngredients") fillIngredients: Boolean = true,
        @Query("addRecipeInformation") addRecipeInformation: Boolean = true,
        @Query("sort") sort: String? = "max-used-ingredients",
        @Query("number") number: Int = 10
    ): SearchResponse

    // ---- PHƯƠNG ÁN DỰ PHÒNG: nếu complexSearch thiếu dữ liệu (xem README) ----

    /** Trả used/missed + số đếm, nhưng KHÔNG có readyInMinutes. */
    @GET("recipes/findByIngredients")
    suspend fun findByIngredients(
        @Query("ingredients") ingredients: String,
        @Query("number") number: Int = 10,
        @Query("ranking") ranking: Int = 2, // 2 = ít nguyên liệu thiếu nhất
        @Query("ignorePantry") ignorePantry: Boolean = true
    ): List<RecipeDto>

    /** Lấy thông tin nhiều món cùng lúc (ids: "1,2,3") để bổ sung readyInMinutes. */
    @GET("recipes/informationBulk")
    suspend fun informationBulk(@Query("ids") ids: String): List<RecipeDto>

    /** Chi tiết 1 món (dùng cho màn Chi tiết – card Tài 3). */
    @GET("recipes/{id}/information")
    suspend fun getRecipeInformation(@Path("id") id: Int): RecipeDto
}
