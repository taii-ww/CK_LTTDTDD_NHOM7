package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.remote.dto.IngredientDto
import com.ute.cuuhotulanh.model.Recipe
import java.util.Locale

private fun normalizeIngredient(name: String): String = name.lowercase(Locale.ROOT)
    .replace(Regex("[^\\p{L}\\s]"), "")
    .trim()
    .split(Regex("\\s+"))
    .joinToString(" ") { word ->
        when {
            word.length > 3 && word.endsWith("es") -> word.dropLast(2)
            word.length > 3 && word.endsWith("s") -> word.dropLast(1)
            else -> word
        }
    }

fun matchesAnyName(name: String, pool: List<String>): Boolean {
    val normalized = normalizeIngredient(name)
    if (normalized.isEmpty()) return false
    return pool.any { item ->
        val stored = normalizeIngredient(item)
        stored.isNotEmpty() && (normalized == stored || (normalized.length >= 3 && stored.length >= 3 &&
            (normalized.contains(stored) || stored.contains(normalized))))
    }
}

fun adjustRecipesForFridge(recipes: List<Recipe>, fridgeApiNames: List<String>): List<Recipe> =
    recipes.map { recipe ->
        val used = recipe.usedNames.toMutableList()
        val seen = used.map(::normalizeIngredient).toMutableSet()
        val missing = mutableListOf<String>()
        var moved = 0
        for (name in recipe.missedNames) {
            if (!seen.add(normalizeIngredient(name))) continue
            if (matchesAnyName(name, fridgeApiNames)) {
                used.add(name)
                moved++
            } else {
                missing.add(name)
            }
        }
        recipe.copy(usedNames = used, missedNames = missing,
            ingredientEnough = recipe.ingredientEnough + moved,
            ingredientMiss = (recipe.ingredientMiss - moved).coerceAtLeast(0))
    }

fun splitByFridge(
    recipeIngredients: List<IngredientDto>,
    fridgeApiNames: List<String>
): Pair<List<String>, List<String>> {
    val seen = mutableSetOf<String>()
    val have = mutableListOf<String>()
    val missing = mutableListOf<String>()
    for (ingredient in recipeIngredients) {
        val name = ingredient.name?.takeIf { it.isNotBlank() } ?: continue
        val normalized = normalizeIngredient(name)
        if (normalized.isEmpty() || !seen.add(normalized)) continue
        val display = ingredient.original ?: name
        val matched = matchesAnyName(name, fridgeApiNames)
        if (matched) have.add(display) else missing.add(display)
    }
    return have to missing
}
