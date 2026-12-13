package com.ute.cuuhotulanh.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_recipes")
data class FavoriteRecipeEntity(
    @PrimaryKey
    @ColumnInfo(name = "recipe_id")
    val recipeId: Int,
    @ColumnInfo(name = "title")
    val title: String,
    @ColumnInfo(name = "image_url")
    val imageUrl: String?,
    @ColumnInfo(name = "ready_in_minutes")
    val readyInMinutes: Int,
    @ColumnInfo(name = "ingredient_enough")
    val ingredientEnough: Int,
    @ColumnInfo(name = "ingredient_miss")
    val ingredientMiss: Int,
    @ColumnInfo(name = "saved_at")
    val savedAt: Long = System.currentTimeMillis()
)
