package com.ute.cuuhotulanh.data.mapper

import com.ute.cuuhotulanh.data.remote.dto.RecipeDto
import com.ute.cuuhotulanh.data.repository.RecipeRepository
import com.ute.cuuhotulanh.model.Recipe

/** DTO -> Recipe. Số "có/thiếu" lấy từ usedIngredientCount / missedIngredientCount. */
fun RecipeDto.toRecipe(): Recipe {
    val used = usedIngredients.orEmpty().mapNotNull { it.name?.trim()?.takeIf(String::isNotEmpty) }
    val missed = missedIngredients.orEmpty().mapNotNull { it.name?.trim()?.takeIf(String::isNotEmpty) }
    return Recipe(
        id = id,
        name = title.orEmpty(),
        imageUrl = image,
        time = readyInMinutes ?: 0, // 0 = không rõ (complexSearch + addRecipeInformation luôn có)
        ingredientEnough = usedIngredientCount ?: used.size, // thiếu số đếm thì đếm theo danh sách
        ingredientMiss = missedIngredientCount ?: missed.size,
        usedNames = used,
        missedNames = missed,
        servings = servings ?: 0,
        steps = analyzedInstructions.orEmpty()
            .flatMap { it.steps.orEmpty() }
            .mapNotNull { it.step?.trim()?.takeIf(String::isNotEmpty) }
    )
}

/** Hàm Repository trả Result<List<Recipe>> (sau khi có model Recipe có thể chuyển vào trong class). */
suspend fun RecipeRepository.findRecipes(
    ingredients: List<String>,
    number: Int = 10
): Result<List<Recipe>> =
    searchRecipeDtos(ingredients, number).map { list -> list.map { it.toRecipe() } }
