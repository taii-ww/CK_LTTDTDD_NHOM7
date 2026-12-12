package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.remote.dto.IngredientDto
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

fun splitByFridge(
    recipeIngredients: List<IngredientDto>,
    fridgeApiNames: List<String>
): Pair<List<String>, List<String>> {
    val fridge = fridgeApiNames.map(::normalizeIngredient).filter { it.isNotEmpty() }
    val seen = mutableSetOf<String>()
    val have = mutableListOf<String>()
    val missing = mutableListOf<String>()
    for (ingredient in recipeIngredients) {
        val name = ingredient.name?.takeIf { it.isNotBlank() } ?: continue
        val normalized = normalizeIngredient(name)
        if (normalized.isEmpty() || !seen.add(normalized)) continue
        val display = ingredient.original ?: name
        val matched = fridge.any { stored ->
            normalized == stored || (normalized.length >= 3 && stored.length >= 3 &&
                (normalized.contains(stored) || stored.contains(normalized)))
        }
        if (matched) have.add(display) else missing.add(display)
    }
    return have to missing
}
