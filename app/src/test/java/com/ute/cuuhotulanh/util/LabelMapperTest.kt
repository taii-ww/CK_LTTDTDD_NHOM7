package com.ute.cuuhotulanh.util

import org.junit.Assert.assertEquals
import org.junit.Test

class LabelMapperTest {
    private val dictionary = mapOf("egg" to "trung", "tomato" to "ca chua", "eggs" to "TRUNG")
    private fun map(labels: List<Pair<String, Float>>, max: Int = 5) =
        mapLabelsToIngredients(labels, max = max, toVietnamese = dictionary::get)

    @Test fun filtersLowConfidence() = assertEquals(emptyList<String>(), map(listOf("egg" to 0.49f)))
    @Test fun dropsUnmapped() = assertEquals(emptyList<String>(), map(listOf("object" to 0.9f)))
    @Test fun deduplicatesIgnoringCase() = assertEquals(listOf("trung"), map(listOf("egg" to 0.9f, "eggs" to 0.8f)))
    @Test fun limitsResults() = assertEquals(listOf("trung"), map(listOf("egg" to 0.9f, "tomato" to 0.8f), 1))
    @Test fun handlesEmptyList() = assertEquals(emptyList<String>(), map(emptyList()))
    @Test fun sortsByConfidence() = assertEquals(listOf("ca chua", "trung"), map(listOf("egg" to 0.6f, "tomato" to 0.9f)))
    @Test fun includesThreshold() = assertEquals(listOf("trung"), map(listOf("egg" to 0.5f)))
    @Test fun handlesZeroLimit() = assertEquals(emptyList<String>(), map(listOf("egg" to 1f), 0))
}
