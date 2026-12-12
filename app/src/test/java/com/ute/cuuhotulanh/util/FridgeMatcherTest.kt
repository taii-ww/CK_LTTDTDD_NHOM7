package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.remote.dto.IngredientDto
import org.junit.Assert.assertEquals
import org.junit.Test

class FridgeMatcherTest {
    private fun ingredient(name: String) = IngredientDto(name = name, original = "1 $name")
    @Test fun exact() = assertEquals(listOf("1 egg"), splitByFridge(listOf(ingredient("egg")), listOf(" EGG ")).first)
    @Test fun plural() = assertEquals(listOf("1 eggs"), splitByFridge(listOf(ingredient("eggs")), listOf("egg")).first)
    @Test fun contains() = assertEquals(listOf("1 chicken breast"), splitByFridge(listOf(ingredient("chicken breast")), listOf("chicken")).first)
    @Test fun missing() = assertEquals(listOf("1 tomato"), splitByFridge(listOf(ingredient("tomato")), listOf("egg")).second)
    @Test fun duplicates() = assertEquals(1, splitByFridge(listOf(ingredient("egg"), ingredient("eggs")), listOf("egg")).first.size)
    @Test fun emptyFridge() = assertEquals(listOf("1 egg"), splitByFridge(listOf(ingredient("egg")), emptyList()).second)
    @Test fun noName() = assertEquals(0, splitByFridge(listOf(IngredientDto(original = "unknown")), listOf("egg")).second.size)
}
