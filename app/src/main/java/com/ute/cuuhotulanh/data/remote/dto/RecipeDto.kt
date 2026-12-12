package com.ute.cuuhotulanh.data.remote.dto

/**
 * Một món ăn trong JSON trả về.
 * Mọi trường để nullable + có giá trị mặc định vì Gson không kiểm tra null của Kotlin:
 * endpoint nào không trả trường nào thì trường đó là null, không làm crash.
 */
data class RecipeDto(
    val id: Int = 0,
    val title: String? = null,
    val image: String? = null,
    val readyInMinutes: Int? = null,
    val servings: Int? = null,
    val summary: String? = null,
    // Có khi dùng fillIngredients=true (complexSearch) hoặc findByIngredients
    val usedIngredientCount: Int? = null,
    val missedIngredientCount: Int? = null,
    val usedIngredients: List<IngredientDto>? = null,
    val missedIngredients: List<IngredientDto>? = null,
    val unusedIngredients: List<IngredientDto>? = null,
    // Có khi addRecipeInformation=true hoặc gọi /information, /informationBulk
    val extendedIngredients: List<IngredientDto>? = null,
    val analyzedInstructions: List<InstructionDto>? = null,
    val instructions: String? = null
)
