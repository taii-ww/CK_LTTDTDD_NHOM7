package com.ute.cuuhotulanh.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class IngredientParserTest {

    @Test
    fun parse_quantitySpaceUnitName_eggs() {
        val parsed = IngredientParser.parse("3 quả trứng")
        assertNotNull(parsed)
        assertEquals(3.0, parsed!!.quantity, 0.0001)
        assertEquals("3", parsed.formattedQuantity)
        assertEquals(IngredientUnit.QUA, parsed.unit)
        assertEquals("trứng", parsed.name)
    }

    @Test
    fun parse_quantityAttachedGramUnit_chicken() {
        val parsed = IngredientParser.parse("350g thịt gà")
        assertNotNull(parsed)
        assertEquals(350.0, parsed!!.quantity, 0.0001)
        assertEquals("350", parsed.formattedQuantity)
        assertEquals(IngredientUnit.GRAM, parsed.unit)
        assertEquals("thịt gà", parsed.name)
    }

    @Test
    fun parse_bulbUnit_onion() {
        val parsed = IngredientParser.parse("2 củ hành")
        assertNotNull(parsed)
        assertEquals(2.0, parsed!!.quantity, 0.0001)
        assertEquals(IngredientUnit.CU, parsed.unit)
        assertEquals("hành", parsed.name)
    }

    @Test
    fun parse_vietnameseDecimalCommaWithKg_rice() {
        val parsed = IngredientParser.parse("1,5 kg gạo")
        assertNotNull(parsed)
        assertEquals(1.5, parsed!!.quantity, 0.0001)
        assertEquals("1.5", parsed.formattedQuantity)
        assertEquals(IngredientUnit.KG, parsed.unit)
        assertEquals("gạo", parsed.name)
    }

    @Test
    fun parse_literAndMilliliterUnits() {
        val milk = IngredientParser.parse("2l sữa tươi")
        assertNotNull(milk)
        assertEquals(2.0, milk!!.quantity, 0.0001)
        assertEquals(IngredientUnit.LIT, milk.unit)
        assertEquals("sữa tươi", milk.name)

        val broth = IngredientParser.parse("500 ml nước dùng")
        assertNotNull(broth)
        assertEquals(500.0, broth!!.quantity, 0.0001)
        assertEquals(IngredientUnit.ML, broth.unit)
        assertEquals("nước dùng", broth.name)
    }

    @Test
    fun parse_boxAndBunchUnits() {
        val yogurt = IngredientParser.parse("2 hộp sữa chua")
        assertNotNull(yogurt)
        assertEquals(IngredientUnit.HOP, yogurt!!.unit)
        assertEquals("sữa chua", yogurt.name)

        val spinach = IngredientParser.parse("1 bó rau muống")
        assertNotNull(spinach)
        assertEquals(IngredientUnit.BO, spinach!!.unit)
        assertEquals("rau muống", spinach.name)
    }

    @Test
    fun parse_extraSpacesAndUppercaseUnits_normalized() {
        val parsed = IngredientParser.parse("   2.5   KG   thịt   bò   ")
        assertNotNull(parsed)
        assertEquals(2.5, parsed!!.quantity, 0.0001)
        assertEquals(IngredientUnit.KG, parsed.unit)
        assertEquals("thịt bò", parsed.name)
    }

    @Test
    fun parse_quantityWithoutExplicitUnit_defaultsToQua() {
        val parsed = IngredientParser.parse("4 cà chua")
        assertNotNull(parsed)
        assertEquals(4.0, parsed!!.quantity, 0.0001)
        assertEquals(IngredientUnit.QUA, parsed.unit)
        assertEquals("cà chua", parsed.name)
    }

    @Test
    fun parse_invalidInputs_returnsNull() {
        assertNull(IngredientParser.parse(""))
        assertNull(IngredientParser.parse("   "))
        assertNull(IngredientParser.parse("trứng gà"))
        assertNull(IngredientParser.parse("0 quả trứng"))
        assertNull(IngredientParser.parse("-3 quả trứng"))
        assertNull(IngredientParser.parse("3 quả"))
        assertNull(IngredientParser.parse("350g"))
        assertNull(IngredientParser.parse("350xyz thịt gà"))
        assertNull(IngredientParser.parse("3 123"))
    }

    @Test
    fun mapUnit_mapsCommonVietnameseSymbols() {
        assertEquals(IngredientUnit.GRAM, IngredientParser.mapUnit("g"))
        assertEquals(IngredientUnit.GRAM, IngredientParser.mapUnit("GR"))
        assertEquals(IngredientUnit.KG, IngredientParser.mapUnit("kg"))
        assertEquals(IngredientUnit.LIT, IngredientParser.mapUnit("l"))
        assertEquals(IngredientUnit.LIT, IngredientParser.mapUnit("Lít"))
        assertEquals(IngredientUnit.QUA, IngredientParser.mapUnit("quả"))
        assertEquals(IngredientUnit.CU, IngredientParser.mapUnit("củ"))
        assertNull(IngredientParser.mapUnit("unknown"))
    }
}
