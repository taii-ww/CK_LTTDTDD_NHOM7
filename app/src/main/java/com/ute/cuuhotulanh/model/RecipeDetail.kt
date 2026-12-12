package com.ute.cuuhotulanh.model

data class RecipeDetail(
    val id: Int,
    val name: String,
    val imageUrl: String?,
    val time: Int,
    val servings: Int,
    val description: String,
    val haveIngredients: List<String>,
    val missingIngredients: List<String>,
    val steps: List<String>
)
