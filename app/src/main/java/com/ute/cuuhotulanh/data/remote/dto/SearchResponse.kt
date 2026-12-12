package com.ute.cuuhotulanh.data.remote.dto

/** Vỏ bọc kết quả của /recipes/complexSearch. */
data class SearchResponse(
    val results: List<RecipeDto>? = null,
    val offset: Int = 0,
    val number: Int = 0,
    val totalResults: Int = 0
)
