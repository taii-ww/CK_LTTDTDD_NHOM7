package com.ute.cuuhotulanh.data.remote.dto

/** Một nguyên liệu trong JSON của Spoonacular (usedIngredients / missedIngredients / extendedIngredients). */
data class IngredientDto(
    val id: Int = 0,
    val name: String? = null,
    val original: String? = null,
    val amount: Double? = null,
    val unit: String? = null,
    val image: String? = null
)
