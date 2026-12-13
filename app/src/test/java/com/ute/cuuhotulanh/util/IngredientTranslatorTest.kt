package com.ute.cuuhotulanh.util

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class IngredientTranslatorTest {

    private val sampleDictionary = linkedMapOf(
        "trung" to "egg",
        "trung ga" to "egg",
        "ca" to "fish",
        "ca chua" to "tomato",
        "ca rot" to "carrot",
        "ca tim" to "eggplant",
        "ca hoi" to "salmon",
        "ca ngu" to "tuna",
        "ca thu" to "mackerel",
        "thit ga" to "chicken",
        "thit bo" to "beef",
        "bo bam" to "ground beef",
        "bo lat" to "butter",
        "bo" to "avocado",
        "hanh tay" to "onion",
        "rau muong" to "water spinach",
        "dau phu" to "tofu",
        "dau xanh" to "mung beans",
        "dau den" to "black beans",
        "dau bap" to "okra",
        "dau que" to "green beans",
        "dau phong" to "peanuts",
        "duong" to "sugar",
        "gao" to "rice",
        "cai trang" to "daikon"
    )

    private val translator = IngredientTranslator(sampleDictionary)

    @Test fun normalizeAccentAndCaseForLookup() {
        val lookup = IngredientTranslator(mapOf("trung" to "egg", "tao" to "apple", "dau" to "bean"))
        assertEquals("trung", lookup.normalize("  TRỨNG  "))
        assertEquals("tao", lookup.normalize(" TáO "))
        assertEquals("dau", lookup.normalize(" ĐẬU "))
        assertEquals("ot chuong do", lookup.normalize("ỚT CHUÔNG ĐỎ"))
        assertEquals("egg", lookup.translate("TrỨnG"))
        assertEquals("apple", lookup.translate(" TÁO "))
        assertNull(lookup.translate("ớt chuông đỏ"))
    }

    // --- TC-F21-01: Chuẩn hóa bỏ dấu tiếng Việt, đ -> d, viết thường, gom khoảng trắng ---

    @Test
    fun normalize_removesAccentsConvertsDAndCollapsesSpaces() {
        assertEquals("dau phu", translator.normalize("  Đậu   Phụ  "))
        assertEquals("dau den", translator.normalize("ĐẬU ĐEN"))
        assertEquals("duong", translator.normalize("  Đường  "))
        assertEquals("ca chua", translator.normalize("   CÀ   CHUA   "))
    }

    // --- TC-F21-02: Xóa số lượng và từ chỉ đơn vị / loại (BR-24, đồng bộ P1) ---

    @Test
    fun normalize_stripsQuantitiesAndUnitPrefixes() {
        assertEquals("trung", translator.normalize("3 quả trứng"))
        assertEquals("thit ga", translator.normalize("350g thịt gà"))
        assertEquals("hanh tay", translator.normalize("2 củ hành tây"))
        assertEquals("gao", translator.normalize("1,5 kg gạo"))
        assertEquals("rau muong", translator.normalize("1 bó rau muống"))
        assertEquals("rau muong", translator.normalize("Bó rau muống"))
        assertEquals("ca chua", translator.normalize("Quả cà chua"))
        assertEquals("ca rot", translator.normalize("Củ cà rốt"))
        assertEquals("cai trang", translator.normalize("Củ cải trắng"))
    }

    @Test
    fun normalize_preservesBeefButterAvocadoWithoutFalseStripping() {
        assertEquals("thit bo", translator.normalize("Thịt bò"))
        assertEquals("bo bam", translator.normalize("Bò bằm"))
        assertEquals("bo lat", translator.normalize("Bơ lạt"))
        assertEquals("bo", translator.normalize("Bơ"))
        assertEquals("bo", translator.normalize("Quả bơ"))
    }

    // --- TC-F21-03: Dịch xuôi Việt -> Anh (có dấu, không dấu, viết hoa, có đơn vị) ---

    @Test
    fun translate_viToEnHandlesVariants() {
        assertEquals("egg", translator.translate("Trứng"))
        assertEquals("egg", translator.translate("trung ga"))
        assertEquals("egg", translator.translate("3 quả trứng"))
        assertEquals("tomato", translator.translate("  CÀ CHUA  "))
        assertEquals("chicken", translator.translate("350g thịt gà"))
        assertEquals("tofu", translator.translate("Đậu phụ"))
        assertEquals("daikon", translator.translate("Củ cải trắng"))
        assertEquals("butter", translator.translate("Bơ lạt"))
    }

    // --- TC-F21-04: Nguyên liệu không có trong từ điển hoặc rỗng trả về null ---

    @Test
    fun translate_unknownOrBlankReturnsNull() {
        assertNull(translator.translate(""))
        assertNull(translator.translate("   "))
        assertNull(translator.translate("món ăn không tồn tại"))
        assertNull(translator.translate("trứng khủng long"))
    }

    // --- TC-F21-05: Dịch ngược Anh -> Việt (dựng map ngược, hỗ trợ số nhiều cơ bản) ---

    @Test
    fun toVietnamese_enToViWorksWithCaseAndPlurals() {
        assertEquals("trung", translator.toVietnamese("egg"))
        assertEquals("trung", translator.toVietnamese("EGG"))
        assertEquals("trung", translator.toVietnamese("eggs"))
        assertEquals("ca chua", translator.toVietnamese("tomato"))
        assertEquals("ca chua", translator.toVietnamese("tomatoes"))
        assertEquals("dau phu", translator.toVietnamese("  Tofu "))
        assertNull(translator.toVietnamese("unknown_ingredient"))
        assertNull(translator.toVietnamese("   "))
    }

    // --- TC-F21-06: translateAll với callback lambda onUnknown ---

    @Test
    fun translateAll_translatesKnownAndReportsUnknownViaLambda() {
        val unknownItems = mutableListOf<String>()
        val result = translator.translateAll(
            names = listOf("3 quả trứng", "Cà chua", "Nguyên liệu lạ", "Đậu phụ", "ABC"),
            onUnknown = { unknown -> unknownItems.add(unknown) }
        )

        assertEquals(listOf("egg", "tomato", "tofu"), result)
        assertEquals(listOf("Nguyên liệu lạ", "ABC"), unknownItems)
    }

    @Test
    fun translateAll_allKnownNeverInvokesOnUnknown() {
        val unknownItems = mutableListOf<String>()
        val result = translator.translateAll(
            names = listOf("Thịt bò", "Hành tây", "Rau muống"),
            onUnknown = { unknownItems.add(it) }
        )

        assertEquals(listOf("beef", "onion", "water spinach"), result)
        assertTrue(unknownItems.isEmpty())
    }

    // --- TC-F01-08: Lọc gợi ý AutoComplete theo tiền tố không dấu, tối đa 5 mục ---

    @Test
    fun suggest_matchesAccentInsensitivePrefixAndCapsAtFive() {
        val suggestionsForCa = translator.suggest("ca")
        assertEquals(5, suggestionsForCa.size)
        assertTrue(suggestionsForCa.all { it.startsWith("ca") })
        assertEquals("ca", suggestionsForCa.first())

        val suggestionsWithAccent = translator.suggest("Cà")
        assertEquals(suggestionsForCa, suggestionsWithAccent)

        val suggestionsForDau = translator.suggest("đậu")
        assertEquals(5, suggestionsForDau.size)
        assertTrue(suggestionsForDau.all { it.startsWith("dau") })
    }

    @Test
    fun suggest_handlesBlankCustomLimitAndNoMatch() {
        assertTrue(translator.suggest("").isEmpty())
        assertTrue(translator.suggest("   ").isEmpty())
        assertTrue(translator.suggest("xyz").isEmpty())
        assertEquals(2, translator.suggest("ca", maxResults = 2).size)
    }

    // --- Kiểm tra toàn vẹn file từ điển thật assets/ingredients_vi_en.json ---

    @Test
    fun assetDictionaryFile_hasAtLeast100UniqueNormalizedEntriesAndValidJson() {
        val candidatePaths = listOf(
            File("src/main/assets/ingredients_vi_en.json"),
            File("app/src/main/assets/ingredients_vi_en.json")
        )
        val assetFile = candidatePaths.firstOrNull { it.exists() }
        assertTrue("Không tìm thấy file assets/ingredients_vi_en.json", assetFile != null)

        val rawJson = assetFile!!.readText(Charsets.UTF_8)

        // Kiểm tra không trùng khóa trong JSON thô
        val keyRegex = Regex("\"([^\"]+)\"\\s*:")
        val rawKeys = keyRegex.findAll(rawJson).map { it.groupValues[1] }.toList()
        assertEquals("Phát hiện khóa trùng lặp trong ingredients_vi_en.json", rawKeys.size, rawKeys.toSet().size)

        val mapType = object : TypeToken<Map<String, String>>() {}.type
        val parsedMap: Map<String, String> = Gson().fromJson(rawJson, mapType)

        assertTrue("Từ điển phải có tối thiểu 100 mục, hiện có ${parsedMap.size}", parsedMap.size >= 100)

        for ((key, value) in parsedMap) {
            assertTrue("Khóa không được rỗng", key.isNotBlank())
            assertTrue("Giá trị tiếng Anh không được rỗng cho khóa '$key'", value.isNotBlank())
            assertEquals(
                "Khóa '$key' chưa được chuẩn hóa theo IngredientTranslator.normalize",
                IngredientTranslator.normalize(key),
                key
            )
        }

        val realTranslator = IngredientTranslator(parsedMap)
        assertEquals("egg", realTranslator.translate("3 quả trứng"))
        assertEquals("chicken", realTranslator.translate("350g thịt gà"))
        assertEquals("tofu", realTranslator.translate("Đậu phụ"))
        assertEquals("daikon", realTranslator.translate("Củ cải trắng"))
        assertEquals("water spinach", realTranslator.translate("1 bó rau muống"))
        assertEquals("beef", realTranslator.translate("Thịt bò"))
        assertEquals("butter", realTranslator.translate("Bơ lạt"))
        assertTrue(realTranslator.suggest("ca").size <= 5)
    }
}
