package com.ute.cuuhotulanh.util

import com.google.gson.JsonParser

data class TranslatedRecipe(
    val name: String,
    val description: String,
    val steps: List<String>,
    val ingredientMap: Map<String, String>
)

fun parseTranslation(
    text: String,
    name: String,
    description: String,
    ingredients: List<String>,
    steps: List<String>
): TranslatedRecipe? {
    val json = text.trim().removePrefix("```json").removePrefix("```")
        .removeSuffix("```").trim()
    return try {
        val root = JsonParser.parseString(json).takeIf { it.isJsonObject }?.asJsonObject ?: return null
        fun translatedString(key: String, fallback: String): String {
            val value = root.get(key)
            return if (value != null && value.isJsonPrimitive && value.asJsonPrimitive.isString) {
                value.asString.takeIf { it.isNotBlank() } ?: fallback
            } else fallback
        }
        fun translatedArray(key: String, originals: List<String>): List<String> {
            val value = root.get(key)
            if (value == null || !value.isJsonArray || value.asJsonArray.size() != originals.size) return originals
            return value.asJsonArray.mapIndexed { index, item ->
                if (item.isJsonPrimitive && item.asJsonPrimitive.isString) {
                    item.asString.takeIf { it.isNotBlank() } ?: originals[index]
                } else originals[index]
            }
        }
        val translatedIngredients = translatedArray("ingredients", ingredients)
        TranslatedRecipe(
            name = translatedString("name", name),
            description = translatedString("description", description),
            steps = translatedArray("steps", steps),
            ingredientMap = ingredients.zip(translatedIngredients).toMap()
        )
    } catch (e: Exception) {
        null
    }
}
