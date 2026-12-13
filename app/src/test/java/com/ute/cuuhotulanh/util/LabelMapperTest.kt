package com.ute.cuuhotulanh.util

import org.junit.Assert.assertEquals
import org.junit.Test

class LabelMapperTest {
    private val dictionary = mapOf("egg" to "trung", "tomato" to "ca chua", "eggs" to "TRUNG", "pepper" to "ot")
    private fun map(labels: List<Pair<String, Float>>, max: Int = 5) =
        mapLabelsToIngredients(labels, max = max, toVietnamese = dictionary::get)

    @Test fun filtersLowConfidence() = assertEquals(emptyList<String>(), map(listOf("egg" to 0.29f)))
    @Test fun dropsUnmapped() = assertEquals(emptyList<String>(), map(listOf("object" to 0.9f)))
    @Test fun deduplicatesIgnoringCase() = assertEquals(listOf("trung"), map(listOf("egg" to 0.9f, "eggs" to 0.8f)))
    @Test fun limitsResults() = assertEquals(listOf("trung"), map(listOf("egg" to 0.9f, "tomato" to 0.8f), 1))
    @Test fun handlesEmptyList() = assertEquals(emptyList<String>(), map(emptyList()))
    @Test fun sortsByConfidence() = assertEquals(listOf("ca chua", "trung"), map(listOf("egg" to 0.6f, "tomato" to 0.9f)))
    @Test fun includesThreshold() = assertEquals(listOf("trung"), map(listOf("egg" to 0.3f)))
    @Test fun matchesLastWord() = assertEquals(listOf("ot"), map(listOf("Bell pepper" to 0.9f)))
    @Test fun matchesPlural() = assertEquals(listOf("trung"), mapLabelsToIngredients(listOf("Eggs" to 0.9f)) { if (it == "egg") "trung" else null })
    @Test fun dropsGeneralFoodLabel() = assertEquals(emptyList<String>(), map(listOf("Food" to 0.9f)))
    @Test fun dropsUnmatchedMultipleWords() = assertEquals(emptyList<String>(), map(listOf("Natural foods" to 0.9f)))
    @Test fun prefersLastWord() = assertEquals(listOf("ot"), map(listOf("Egg pepper" to 0.9f)))
    @Test fun matchesPluralLastWord() = assertEquals(listOf("ot"), map(listOf("Bell peppers" to 0.9f)))
    @Test fun handlesZeroLimit() = assertEquals(emptyList<String>(), map(listOf("egg" to 1f), 0))
}
