package com.ute.cuuhotulanh.ui.fridge

import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.util.SimpleDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FridgeFragmentHelperTest {

    private fun entity(
        id: Long,
        expiryDate: String?,
        updatedAt: Long
    ) = IngredientEntity(
        id = id,
        ingredientId = "item_$id",
        NameVi = "Món $id",
        apiName = "item",
        category = "Rau củ",
        quantity = 1.0,
        unit = "Quả",
        expiryDate = expiryDate,
        updatedAt = updatedAt
    )

    @Test
    fun sortIngredients_earliestExpiryFirst_sameExpiryNewestUpdatedAt_emptyLast() {
        val list = listOf(
            entity(id = 1L, expiryDate = "", updatedAt = 999L),
            entity(id = 2L, expiryDate = "05/01/2027", updatedAt = 500L),
            entity(id = 3L, expiryDate = "20/12/2026", updatedAt = 100L),
            entity(id = 4L, expiryDate = "20/12/2026", updatedAt = 300L),
            entity(id = 5L, expiryDate = null, updatedAt = 1000L)
        )

        val sortedIds = FridgeFragment.sortIngredients(list).map { it.id }
        assertEquals(listOf(4L, 3L, 2L, 5L, 1L), sortedIds)
    }

    @Test
    fun isExpiringSoon_respectsBr08_3DaysTodayAndOverdue() {
        val today = SimpleDate(13, 12, 2026)

        assertTrue(FridgeFragment.isExpiringSoon("10/12/2026", today))
        assertTrue(FridgeFragment.isExpiringSoon("13/12/2026", today))
        assertTrue(FridgeFragment.isExpiringSoon("16/12/2026", today))
        assertFalse(FridgeFragment.isExpiringSoon("17/12/2026", today))
        assertFalse(FridgeFragment.isExpiringSoon("", today))
    }

    @Test
    fun formatQuantity_preservesDecimalsAndTrimsTrailingZeroes() {
        assertEquals("3", FridgeFragment.formatQuantity(3.0))
        assertEquals("1.5", FridgeFragment.formatQuantity(1.5))
        assertEquals("0.25", FridgeFragment.formatQuantity(0.25))
    }
}
