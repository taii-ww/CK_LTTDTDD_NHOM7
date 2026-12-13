package com.ute.cuuhotulanh.util

import java.util.Locale

fun mapLabelsToIngredients(
    labels: List<Pair<String, Float>>,
    minConfidence: Float = 0.5f,
    max: Int = 5,
    toVietnamese: (String) -> String?
): List<String> {
    if (max <= 0) return emptyList()
    return labels.asSequence()
        .filter { it.second >= minConfidence }
        .sortedByDescending { it.second }
        .mapNotNull { toVietnamese(it.first)?.trim()?.takeIf(String::isNotEmpty) }
        .distinctBy { it.lowercase(Locale.ROOT) }
        .take(max)
        .toList()
}
