package com.ute.cuuhotulanh.util

import org.junit.Assert.assertEquals
import org.junit.Test

class ScanMapperTest {
    private val dictionary = mapOf("egg" to "trung", "pepper" to "ot")
    @Test fun prefersGeminiName() = assertEquals(listOf(ScanResult("trứng gà", null, "eggs")), toScanResults(listOf(ScanItem("Eggs", "trứng gà", null)), dictionary::get))
    @Test fun matchesLastWord() = assertEquals(listOf(ScanResult("ot", "20/12/2026", "bell pepper")), toScanResults(listOf(ScanItem("bell pepper", null, "20/12/2026")), dictionary::get))
    @Test fun usesGeminiName() = assertEquals(listOf(ScanResult("táo", null, "apple")), toScanResults(listOf(ScanItem("apple", " táo ", null)), dictionary::get))
    @Test fun dropsMissingVietnamese() = assertEquals(emptyList<ScanResult>(), toScanResults(listOf(ScanItem("apple", " ", null)), dictionary::get))
    @Test fun deduplicatesIgnoringCase() = assertEquals(1, toScanResults(listOf(ScanItem("apple", "Táo", null), ScanItem("pear", "táo", null)), dictionary::get).size)
}
