package com.ute.cuuhotulanh.util

import org.junit.Assert.assertEquals
import org.junit.Test

class ScanParserTest {
    @Test fun parsesJson() = assertEquals(listOf(ScanItem("egg", "trứng", null)), parseScanResponse("""{"items":[{"name_en":"egg","name_vi":"trứng","expiry":null}]}"""))
    @Test fun parsesFencedJson() = assertEquals("egg", parseScanResponse("```json\n{\"items\":[{\"name_en\":\"egg\"}]}\n```").single().nameEn)
    @Test fun rejectsInvalidJson() = assertEquals(emptyList<ScanItem>(), parseScanResponse("broken"))
    @Test fun dropsMissingName() = assertEquals(emptyList<ScanItem>(), parseScanResponse("""{"items":[{"name_vi":"trứng"},{"name_en":" "}]}"""))
    @Test fun deduplicatesNames() = assertEquals(1, parseScanResponse("""{"items":[{"name_en":"Egg"},{"name_en":"egg"}]}""").size)
    @Test fun handlesExpiry() = assertEquals(listOf(null, "20/12/2026"), parseScanResponse("""{"items":[{"name_en":"egg","expiry":null},{"name_en":"milk","expiry":"20/12/2026"}]}""").map { it.expiry })
    @Test fun limitsItems() = assertEquals(8, parseScanResponse((1..10).joinToString(",", "{\"items\":[", "]}") { "{\"name_en\":\"item$it\"}" }).size)
}
