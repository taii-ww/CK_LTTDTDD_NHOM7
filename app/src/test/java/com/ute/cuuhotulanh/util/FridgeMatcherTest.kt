package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.remote.dto.IngredientDto
import com.ute.cuuhotulanh.model.Recipe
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

    private fun recipe(missing: List<String> = listOf("egg", "tomato"), missCount: Int = missing.size) =
        Recipe(1, "dish", null, 10, 1, missCount, listOf("garlic"), missing)

    @Test fun adjustEmptyFridge() {
        val original = recipe()
        assertEquals(original, adjustRecipesForFridge(listOf(original), emptyList()).single())
    }
    @Test fun adjustOneMatch() {
        val result = adjustRecipesForFridge(listOf(recipe()), listOf("egg")).single()
        assertEquals(listOf("garlic", "egg"), result.usedNames)
        assertEquals(listOf("tomato"), result.missedNames)
        assertEquals(2, result.ingredientEnough)
        assertEquals(1, result.ingredientMiss)
    }
    @Test fun adjustPlural() {
        assertEquals(listOf("garlic", "egg"), adjustRecipesForFridge(listOf(recipe()), listOf("eggs")).single().usedNames)
    }
    @Test fun adjustNoMatch() {
        val original = recipe()
        assertEquals(original, adjustRecipesForFridge(listOf(original), listOf("rice")).single())
    }
    @Test fun adjustAllMatches() {
        val result = adjustRecipesForFridge(listOf(recipe()), listOf("egg", "tomato")).single()
        assertEquals(0, result.ingredientMiss)
        assertEquals(emptyList<String>(), result.missedNames)
    }
    @Test fun adjustNeverNegative() {
        assertEquals(0, adjustRecipesForFridge(listOf(recipe(missCount = 0)), listOf("egg")).single().ingredientMiss)
    }
    @Test fun adjustDoesNotDuplicateNames() {
        val result = adjustRecipesForFridge(listOf(recipe(listOf("eggs", "egg", "garlic"))), listOf("egg")).single()
        assertEquals(listOf("garlic", "eggs"), result.usedNames)
        assertEquals(emptyList<String>(), result.missedNames)
        assertEquals(2, result.ingredientEnough)
    }
}
