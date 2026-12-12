package com.ute.cuuhotulanh.model

data class Recipe(
    val id: Int,
    val name: String,
    val imageUrl: String?,
    val time: Int,                  // phút
    val ingredientEnough: Int,      // số NL đã có
    val ingredientMiss: Int,        // số NL còn thiếu
    val usedNames: List<String> = emptyList(),
    val missedNames: List<String> = emptyList(),
    val servings: Int = 0,
    val steps: List<String> = emptyList()
)
