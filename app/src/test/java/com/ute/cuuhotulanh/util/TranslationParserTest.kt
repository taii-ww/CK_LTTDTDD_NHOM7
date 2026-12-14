package com.ute.cuuhotulanh.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TranslationParserTest {
    private val ingredients = listOf("1 egg", "2 tomatoes")
    private val steps = listOf("Mix", "Cook")
    private val json = """{"name":"Món trứng","description":"Món ngon","ingredients":["1 quả trứng","2 quả cà chua"],"steps":["Trộn","Nấu"]}"""

    private fun parse(text: String) = parseTranslation(text, "Egg dish", "Tasty", ingredients, steps)

    @Test fun valid() {
        val result = parse(json)!!
        assertEquals("Món trứng", result.name)
        assertEquals("Món ngon", result.description)
        assertEquals(listOf("Trộn", "Nấu"), result.steps)
        assertEquals(mapOf("1 egg" to "1 quả trứng", "2 tomatoes" to "2 quả cà chua"), result.ingredientMap)
    }
    @Test fun fenced() = assertEquals("Món trứng", parse("```json\n$json\n```")!!.name)
    @Test fun invalidJson() = assertNull(parse("{broken"))
    @Test fun missingFields() {
        val result = parse("{}")!!
        assertEquals("Egg dish", result.name)
        assertEquals("Tasty", result.description)
        assertEquals(steps, result.steps)
        assertEquals(ingredients.associateWith { it }, result.ingredientMap)
    }
    @Test fun wrongStepCount() {
        assertEquals(steps, parse("""{"steps":["Trộn"]}""")!!.steps)
    }
    @Test fun wrongIngredientCount() {
        assertEquals(ingredients.associateWith { it }, parse("""{"ingredients":["Trứng"]}""")!!.ingredientMap)
    }
    @Test fun emptyStringsFallback() {
        val result = parse("""{"name":" ","description":"","ingredients":["", "Cà chua"],"steps":["Trộn", ""]}""")!!
        assertEquals("Egg dish", result.name)
        assertEquals("Tasty", result.description)
        assertEquals(listOf("Trộn", "Cook"), result.steps)
        assertEquals("1 egg", result.ingredientMap["1 egg"])
    }
}
