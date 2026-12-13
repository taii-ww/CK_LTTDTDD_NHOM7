package com.ute.cuuhotulanh.util

import java.util.Locale

fun mapLabelsToIngredients(
    labels: List<Pair<String, Float>>,
    minConfidence: Float = 0.3f,
    max: Int = 5,
    toVietnamese: (String) -> String?
): List<String> {
    if (max <= 0) return emptyList()
    return labels.asSequence()
        .filter { it.second >= minConfidence }
        .sortedByDescending { it.second }
        .mapNotNull { (label, _) ->
            val normalized = label.trim().lowercase(Locale.ROOT)
            fun candidates(word: String): List<String> = buildList {
                add(word)
                if (word.endsWith("es") && word.length > 2) add(word.dropLast(2))
                if (word.endsWith("s") && word.length > 1) add(word.dropLast(1))
            }
            val words = normalized.split(Regex("\\s+")).filter { it.isNotEmpty() }
            val attempts = candidates(normalized) + if (words.size > 1) {
                (listOf(words.last()) + words.dropLast(1)).flatMap(::candidates)
            } else emptyList()
            attempts.asSequence().distinct().mapNotNull { toVietnamese(it)?.trim()?.takeIf(String::isNotEmpty) }.firstOrNull()
        }
        .distinctBy { it.lowercase(Locale.ROOT) }
        .take(max)
        .toList()
}
