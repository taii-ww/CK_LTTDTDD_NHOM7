package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.local.IngredientEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class FridgeSearchNamesTest {
    private val today = SimpleDate(10, 1, 2025)
    private fun item(name: String, expiry: String? = null) = IngredientEntity(
        ingredientId = name, NameVi = name, apiName = name, category = "", quantity = 1.0,
        unit = "", expiryDate = expiry
    )
    private fun select(vararg items: IngredientEntity) = pickFridgeSearchNames(items.toList(), today)

    @Test fun emptyFridge() = assertEquals(emptyList<String>(), select())
    @Test fun expiringFirstByDate() = assertEquals(
        listOf("Trứng", "Cà", "Sữa"),
        select(item("Sữa", "20/01/2025"), item("Cà", "13/01/2025"), item("Trứng", "09/01/2025"))
    )
    @Test fun duplicateNamesKeepEarliest() = assertEquals(
        listOf("TRỨNG", "Cà"), select(item(" trứng ", "20/01/2025"), item("Cà", "14/01/2025"), item("TRỨNG", "11/01/2025"))
    )
    @Test fun limitEight() = assertEquals(8, select(*(1..10).map { item("Món $it") }.toTypedArray()).size)
    @Test fun missingDatesLast() = assertEquals(
        listOf("Cà", "Trứng", "Sữa"), select(item("Trứng"), item("Cà", "20/01/2025"), item("Sữa", "sai"))
    )
}
