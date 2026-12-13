package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.local.IngredientEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class SuggestionIngredientsTest {
    private val today = SimpleDate(10, 1, 2025)
    private fun item(name: String, date: String? = null) = IngredientEntity(
        ingredientId = name, NameVi = name, apiName = name, category = "", quantity = 1.0,
        unit = "", expiryDate = date
    )
    private fun select(vararg items: IngredientEntity) = pickSuggestionIngredients(items.toList(), today).map { it.apiName }

    @Test fun emptyFridge() { assertEquals(emptyList<String>(), select()) }
    @Test fun expiringPreferred() { assertEquals(listOf("egg"), select(item("milk", "14/01/2025"), item("egg", "13/01/2025"))) }
    @Test fun expiredIncluded() { assertEquals(listOf("egg"), select(item("milk"), item("egg", "09/01/2025"))) }
    @Test fun noExpiringUsesAll() { assertEquals(listOf("milk", "egg"), select(item("milk"), item("egg", "14/01/2025"))) }
    @Test fun limitFive() { assertEquals(5, select(*(1..6).map { item("item$it") }.toTypedArray()).size) }
    @Test fun noExpiryDate() { assertEquals(listOf("egg"), select(item("egg"))) }
    @Test fun deduplicates() { assertEquals(listOf(" egg "), select(item(" egg "), item("EGG"))) }
}
