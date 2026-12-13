package com.ute.cuuhotulanh.data.mapper

import com.ute.cuuhotulanh.data.local.FavoriteRecipeEntity
import com.ute.cuuhotulanh.model.Recipe
import com.ute.cuuhotulanh.model.RecipeDetail

fun Recipe.toFavoriteEntity(savedAt: Long = System.currentTimeMillis()): FavoriteRecipeEntity {
    return FavoriteRecipeEntity(
        recipeId = id,
        title = name.trim(),
        imageUrl = imageUrl?.trim()?.takeIf { it.isNotEmpty() },
        readyInMinutes = time.coerceAtLeast(0),
        ingredientEnough = ingredientEnough.coerceAtLeast(0),
        ingredientMiss = ingredientMiss.coerceAtLeast(0),
        savedAt = savedAt
    )
}

fun RecipeDetail.toFavoriteEntity(savedAt: Long = System.currentTimeMillis()): FavoriteRecipeEntity {
    return FavoriteRecipeEntity(
        recipeId = id,
        title = name.trim(),
        imageUrl = imageUrl?.trim()?.takeIf { it.isNotEmpty() },
        readyInMinutes = time.coerceAtLeast(0),
        ingredientEnough = haveIngredients.size,
        ingredientMiss = missingIngredients.size,
        savedAt = savedAt
    )
}

fun FavoriteRecipeEntity.toRecipe(): Recipe {
    return Recipe(
        id = recipeId,
        name = title,
        imageUrl = imageUrl,
        time = readyInMinutes.coerceAtLeast(0),
        ingredientEnough = ingredientEnough.coerceAtLeast(0),
        ingredientMiss = ingredientMiss.coerceAtLeast(0)
    )
}
