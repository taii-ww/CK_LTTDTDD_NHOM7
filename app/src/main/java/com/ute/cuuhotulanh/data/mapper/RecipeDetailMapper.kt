package com.ute.cuuhotulanh.data.mapper

import com.ute.cuuhotulanh.data.remote.dto.RecipeDto
import com.ute.cuuhotulanh.model.RecipeDetail
import com.ute.cuuhotulanh.util.splitByFridge
import com.ute.cuuhotulanh.util.stripHtml

fun RecipeDto.toDetail(fridgeApiNames: List<String>): RecipeDetail {
    val summaryText = summary.orEmpty().stripHtml()
    val description = if (summaryText.length > 240) summaryText.take(240).trimEnd() + "…" else summaryText
    val analyzedSteps = analyzedInstructions.orEmpty().flatMap { it.steps.orEmpty() }
        .mapNotNull { it.step?.stripHtml()?.takeIf(String::isNotBlank) }
    val steps = analyzedSteps.ifEmpty {
        instructions.orEmpty().stripHtml().lines().filter { it.isNotBlank() }
    }
    val (have, missing) = splitByFridge(extendedIngredients.orEmpty(), fridgeApiNames)
    return RecipeDetail(id, title.orEmpty(), image, readyInMinutes ?: 0, servings ?: 0,
        description, have, missing, steps)
}
