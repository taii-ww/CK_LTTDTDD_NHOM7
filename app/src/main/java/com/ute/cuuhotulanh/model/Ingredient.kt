package com.ute.cuuhotulanh.model

data class Ingredient(
    val id: Long = 0,
    val name: String,
    val quantity: Int,
    val unit: String,
    val expiry: String,
    val shouldUseSoon: Boolean = false,
    val imageRes: Int,
    val formattedQuantity: String = quantity.toString()
)