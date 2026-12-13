package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.local.IngredientEntity
import java.util.Locale

fun pickFridgeSearchNames(ingredients: List<IngredientEntity>, today: SimpleDate = SimpleDate.today()): List<String> =
    ingredients.asSequence()
        .filter { it.NameVi.isNotBlank() }
        .sortedWith(compareBy<IngredientEntity>(
            { !RecipeFilters.isExpiringSoon(it.expiryDate, today) },
            { it.expiryDate?.let(Validators::parseFlexibleDate) == null },
            { it.expiryDate?.let(Validators::parseFlexibleDate) }
        ))
        .map { it.NameVi.trim() }
        .distinctBy { it.lowercase(Locale.ROOT) }
        .take(8)
        .toList()

fun pickSuggestionIngredients(ingredients: List<IngredientEntity>, today: SimpleDate = SimpleDate.today()): List<IngredientEntity> {
    val available = ingredients.filter { it.apiName.isNotBlank() }
    val expiring = available.filter { RecipeFilters.isExpiringSoon(it.expiryDate, today) }
    return (expiring.ifEmpty { available })
        .distinctBy { it.apiName.trim().lowercase(Locale.ROOT) }
        .take(5)
}
