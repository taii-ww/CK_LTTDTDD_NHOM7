package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.model.Recipe
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RecipeFiltersTest {

    private val sampleTranslator = IngredientTranslator(
        linkedMapOf(
            "trung" to "egg",
            "ca chua" to "tomato",
            "thit ga" to "chicken",
            "hanh tay" to "onion",
            "ca tim" to "eggplant"
        )
    )

    private val recipes = listOf(
        Recipe(
            id = 1,
            name = "Trứng xào cà chua",
            imageUrl = null,
            time = 10,
            ingredientEnough = 2,
            ingredientMiss = 2,
            usedNames = listOf("eggs", "cherry tomatoes"),
            missedNames = listOf("green onion", "oil")
        ),
        Recipe(
            id = 2,
            name = "Bánh mì ốp la",
            imageUrl = null,
            time = 15, // biên đúng 15 phút (BR-07)
            ingredientEnough = 2,
            ingredientMiss = 0,
            usedNames = listOf("egg", "bread"),
            missedNames = emptyList()
        ),
        Recipe(
            id = 3,
            name = "Gà kho gừng",
            imageUrl = null,
            time = 16, // vượt quá 15 phút -> không phải nấu nhanh
            ingredientEnough = 3,
            ingredientMiss = 1,
            usedNames = listOf("chicken breast", "ginger"),
            missedNames = listOf("fish sauce")
        ),
        Recipe(
            id = 4,
            name = "Cà tím nướng mỡ hành",
            imageUrl = null,
            time = 12,
            ingredientEnough = 1,
            ingredientMiss = 1,
            usedNames = listOf("eggplant"),
            missedNames = listOf("scallion")
        ),
        Recipe(
            id = 5,
            name = "Món chưa rõ thời gian",
            imageUrl = null,
            time = 0, // readyInMinutes == null
            ingredientEnough = 2,
            ingredientMiss = 3,
            usedNames = listOf("tomato", "onion"),
            missedNames = listOf("garlic", "salt", "pepper")
        )
    )

    // --- BR-07 & TC-F06-01: Bộ lọc quick (readyInMinutes != null && <= 15) ---

    @Test
    fun quick_filtersRecipesWithKnownTimeUpTo15Minutes_tcF06_01() {
        val result = RecipeFilters.apply(recipes, filters = listOf(RecipeFilters.quick))

        assertEquals(listOf(1, 2, 4), result.map { it.id })
        assertTrue(result.all { it.readyInMinutes != null && it.readyInMinutes!! <= 15 })
    }

    @Test
    fun quick_boundaryValues_handlesNullZeroNegative15And16_br07() {
        val unknown = Recipe(10, "Không rõ", null, 0, 1, 1)
        val negative = Recipe(11, "Âm", null, -5, 1, 1)
        val oneMin = Recipe(12, "1 phút", null, 1, 1, 1)
        val fifteenMin = Recipe(13, "15 phút", null, 15, 1, 1)
        val sixteenMin = Recipe(14, "16 phút", null, 16, 1, 1)

        assertNull(unknown.readyInMinutes)
        assertNull(negative.readyInMinutes)
        assertFalse(RecipeFilters.quick(unknown))
        assertFalse(RecipeFilters.quick(negative))
        assertTrue(RecipeFilters.quick(oneMin))
        assertTrue(RecipeFilters.quick(fifteenMin))
        assertFalse(RecipeFilters.quick(sixteenMin))
    }

    // --- TC-F06-02 & BR-33: Sắp xếp "Ít nguyên liệu nhất" bằng sortedBy ---

    @Test
    fun apply_sortByFewestMissing_ordersAscendingAndPreservesTieOrder_tcF06_02() {
        val result = RecipeFilters.apply(
            recipes = recipes,
            filters = emptyList(),
            sortByFewestMissing = true
        )

        // ingredientMiss: id=2 (0), id=3 (1), id=4 (1), id=1 (2), id=5 (3)
        assertEquals(listOf(2, 3, 4, 1, 5), result.map { it.id })
        assertEquals(listOf(0, 1, 1, 2, 3), result.map { it.ingredientMiss })
    }

    // --- TC-F06-03: Kết hợp "Nấu nhanh" + "Ít nguyên liệu nhất" ---

    @Test
    fun apply_quickAndFewestMissingTogether_filtersAndSorts_tcF06_03() {
        val result = RecipeFilters.apply(
            recipes = recipes,
            filters = listOf(RecipeFilters.quick),
            sortByFewestMissing = true
        )

        // Sau quick: id=1 (miss=2), id=2 (miss=0), id=4 (miss=1) -> sắp xếp: 2, 4, 1
        assertEquals(listOf(2, 4, 1), result.map { it.id })
    }

    // --- TC-F06-04: Tắt hết bộ lọc -> giữ nguyên danh sách gốc ---

    @Test
    fun apply_noFiltersAndNoSort_returnsOriginalListInOrder_tcF06_04() {
        val result = RecipeFilters.apply(
            recipes = recipes,
            filters = emptyList(),
            sortByFewestMissing = false
        )

        assertEquals(recipes, result)
    }

    // --- TC-F06-05: Số lượng kết quả khớp chính xác sau khi áp dụng bộ lọc ---

    @Test
    fun apply_resultCountMatchesFilteredRecipes_tcF06_05() {
        val allCount = RecipeFilters.apply(recipes).size
        val quickCount = RecipeFilters.apply(recipes, listOf(RecipeFilters.quick)).size
        val enoughCount = RecipeFilters.apply(recipes, listOf(RecipeFilters.enoughIngredients)).size
        val maxOneMissingCount = RecipeFilters.apply(recipes, listOf(RecipeFilters.maxMissing(1))).size

        assertEquals(5, allCount)
        assertEquals(3, quickCount)
        assertEquals(1, enoughCount)
        assertEquals(3, maxOneMissingCount)
    }

    // --- TC-F06-06 & BR-33: Bộ lọc bậc cao usesExpiring(expiringNames) và kết hợp nhiều filter bằng all {} ---

    @Test
    fun usesExpiring_matchesExpiringIngredientsAndAvoidsFalsePositives_tcF06_06() {
        val filterByEgg = RecipeFilters.usesExpiring(listOf("egg"))
        val matchedEgg = RecipeFilters.apply(recipes, listOf(filterByEgg))

        // id=1 ("eggs"), id=2 ("egg") khớp; id=4 ("eggplant") KHÔNG bị khớp nhầm
        assertEquals(listOf(1, 2), matchedEgg.map { it.id })

        val filterByTomato = RecipeFilters.usesExpiring(listOf("Cà chua"), sampleTranslator)
        val matchedTomato = RecipeFilters.apply(recipes, listOf(filterByTomato))

        // id=1 ("cherry tomatoes") và id=5 ("tomato") đều khớp
        assertEquals(listOf(1, 5), matchedTomato.map { it.id })
    }

    @Test
    fun usesExpiring_combinedWithQuickAndFewestMissing_usesAndLogic_tcF06_06() {
        val filter = listOf(
            RecipeFilters.quick,
            RecipeFilters.usesExpiring(listOf("tomato", "egg"))
        )

        val result = RecipeFilters.apply(
            recipes = recipes,
            filters = filter,
            sortByFewestMissing = true
        )

        // id=5 dùng tomato nhưng time=0 bị loại bởi quick; còn id=2 (miss=0) rồi id=1 (miss=2)
        assertEquals(listOf(2, 1), result.map { it.id })
    }

    @Test
    fun usesExpiring_withEmptyExpiringList_returnsNoRecipes() {
        val result = RecipeFilters.apply(recipes, listOf(RecipeFilters.usesExpiring(emptyList())))
        assertTrue(result.isEmpty())
    }

    // --- TC-F06-07: Món không rõ thời gian bị loại khỏi quick; không có món khớp trả rỗng; sắp xếp FASTEST ---

    @Test
    fun apply_unknownTimeExcludedByQuickAndNoMatchReturnsEmpty_tcF06_07() {
        val unknownOnly = listOf(recipes.last()) // time = 0
        assertTrue(RecipeFilters.apply(unknownOnly, listOf(RecipeFilters.quick)).isEmpty())

        val impossible = RecipeFilters.apply(
            recipes = recipes,
            filters = listOf(
                RecipeFilters.quick,
                RecipeFilters.usesExpiring(listOf("chicken")) // id=3 dùng chicken nhưng time=16
            )
        )
        assertTrue(impossible.isEmpty())
    }

    @Test
    fun apply_sortByFastest_putsUnknownTimeAtEnd() {
        val result = RecipeFilters.apply(
            recipes = recipes,
            filters = emptyList(),
            sort = RecipeSort.FASTEST
        )

        // time: id=1 (10), id=4 (12), id=2 (15), id=3 (16), id=5 (0 -> null -> cuối danh sách)
        assertEquals(listOf(1, 4, 2, 3, 5), result.map { it.id })
    }

    // --- BR-08: Trích xuất nguyên liệu sắp hết hạn từ tủ lạnh (<= 3 ngày hoặc đã quá hạn) ---

    @Test
    fun extractExpiringNames_followsBr08ThreeDayThresholdAndExpired() {
        val today = SimpleDate(day = 15, month = 6, year = 2026)
        val fridgeItems = listOf(
            IngredientEntity(
                id = 1,
                ingredientId = "ca_chua",
                NameVi = "Cà chua",
                apiName = "tomato",
                category = "Rau củ",
                quantity = 3.0,
                unit = "Quả",
                expiryDate = "18/06/2026" // còn đúng 3 ngày -> sắp hết hạn
            ),
            IngredientEntity(
                id = 2,
                ingredientId = "trung",
                NameVi = "Trứng",
                apiName = "egg",
                category = "Trứng",
                quantity = 6.0,
                unit = "Quả",
                expiryDate = "14/06/2026" // đã quá hạn -> vẫn cảnh báo
            ),
            IngredientEntity(
                id = 3,
                ingredientId = "thit_ga",
                NameVi = "Thịt gà",
                apiName = "chicken",
                category = "Thịt",
                quantity = 500.0,
                unit = "Gram",
                expiryDate = "22/06/2026" // còn 7 ngày -> chưa sắp hết hạn
            ),
            IngredientEntity(
                id = 4,
                ingredientId = "hanh_tay",
                NameVi = "Hành tây",
                apiName = "onion",
                category = "Rau củ",
                quantity = 2.0,
                unit = "Củ",
                expiryDate = null
            )
        )

        val expiring = RecipeFilters.extractExpiringNames(fridgeItems, today)

        assertTrue("tomato" in expiring)
        assertTrue("Cà chua" in expiring)
        assertTrue("egg" in expiring)
        assertTrue("Trứng" in expiring)
        assertFalse("chicken" in expiring)
        assertFalse("onion" in expiring)
    }
}
