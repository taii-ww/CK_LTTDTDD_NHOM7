package com.ute.cuuhotulanh.data.repository

import com.ute.cuuhotulanh.data.local.IngredientDao
import com.ute.cuuhotulanh.data.local.IngredientEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class IngredientRepositoryTest {

    private class FakeIngredientDao(
        initialItems: List<IngredientEntity> = emptyList(),
        var forceInsertFail: Boolean = false,
        var forceUpdateFail: Boolean = false
    ) : IngredientDao {
        private var nextId = (initialItems.maxOfOrNull { it.id } ?: 0L) + 1L
        val items = initialItems.toMutableList()
        private val flow = MutableStateFlow(items.toList())

        override fun getAllIngredients(): Flow<List<IngredientEntity>> = flow

        override suspend fun getIngredientById(id: Long): IngredientEntity? =
            items.firstOrNull { it.id == id }

        override suspend fun getByIngredientUnitAndExpiry(
            ingredientId: String,
            unit: String,
            expiryDate: String
        ): IngredientEntity? = items.firstOrNull {
            it.ingredientId == ingredientId && it.unit == unit && (it.expiryDate ?: "") == expiryDate
        }

        override suspend fun getByNormalizedIngredientAndUnit(
            normalizedIngredientId: String,
            normalizedUnit: String
        ): List<IngredientEntity> = items
            .filter {
                IngredientDao.normalizeIngredientId(it.ingredientId) == normalizedIngredientId &&
                    IngredientDao.normalizeUnit(it.unit).lowercase() == normalizedUnit
            }
            .sortedBy { it.id }

        override suspend fun insertIngredient(ingredient: IngredientEntity): Long {
            if (forceInsertFail) return -1L
            val id = if (ingredient.id > 0L) ingredient.id else nextId++
            items.add(ingredient.copy(id = id))
            flow.value = items.toList()
            return id
        }

        override suspend fun updateIngredient(ingredient: IngredientEntity): Int {
            if (forceUpdateFail) return 0
            val index = items.indexOfFirst { it.id == ingredient.id }
            if (index == -1) return 0
            items[index] = ingredient
            flow.value = items.toList()
            return 1
        }

        override suspend fun deleteIngredient(ingredient: IngredientEntity): Int {
            val removed = items.removeAll { it.id == ingredient.id }
            flow.value = items.toList()
            return if (removed) 1 else 0
        }

        override suspend fun deleteIngredients(ingredients: List<IngredientEntity>): Int {
            val ids = ingredients.map { it.id }.toSet()
            val before = items.size
            items.removeAll { it.id in ids }
            flow.value = items.toList()
            return before - items.size
        }

        override suspend fun deleteIngredientById(id: Long): Int {
            val before = items.size
            items.removeAll { it.id == id }
            flow.value = items.toList()
            return before - items.size
        }
    }

    private fun entity(
        id: Long = 0L,
        ingredientId: String = "trung_ga",
        nameVi: String = "Trứng gà",
        unit: String = "Quả",
        quantity: Double = 2.0,
        expiryDate: String? = "20/12/2026",
        note: String? = null,
        updatedAt: Long = 100L
    ) = IngredientEntity(
        id = id,
        ingredientId = ingredientId,
        NameVi = nameVi,
        apiName = "egg",
        category = "Trứng",
        quantity = quantity,
        unit = unit,
        expiryDate = expiryDate,
        note = note,
        createdAt = 100L,
        updatedAt = updatedAt
    )

    @Test
    fun sameIngredientAndUnitDifferentExpiry_mergesQuantityAndKeepsEarliestValidDate() = runBlocking {
        val dao = FakeIngredientDao(
            listOf(entity(id = 1L, expiryDate = "05/01/2027", quantity = 3.0, note = "Ngăn mát"))
        )
        val repo = IngredientRepository(dao)

        val resultId = repo.addIngredient(
            entity(ingredientId = "  Trung Ga ", unit = " quả ", quantity = 4.0, expiryDate = "20/12/2026", note = "  ")
        )

        assertEquals(1L, resultId)
        assertEquals(1, dao.items.size)
        val merged = dao.items.single()
        assertEquals(7.0, merged.quantity, 0.0001)
        assertEquals("20/12/2026", merged.expiryDate)
        assertEquals("Ngăn mát", merged.note)
        assertTrue(merged.updatedAt > 100L)
    }

    @Test
    fun emptyExpiryOnExisting_prefersValidIncomingExpiry() = runBlocking {
        val dao = FakeIngredientDao(
            listOf(entity(id = 1L, expiryDate = "", quantity = 2.0, note = "Cũ"))
        )
        val repo = IngredientRepository(dao)

        val resultId = repo.addIngredient(
            entity(quantity = 3.0, expiryDate = "25/12/2026", note = "Mới hơn")
        )

        assertEquals(1L, resultId)
        val merged = dao.items.single()
        assertEquals(5.0, merged.quantity, 0.0001)
        assertEquals("25/12/2026", merged.expiryDate)
        assertEquals("Mới hơn", merged.note)
    }

    @Test
    fun differentUnit_insertsSeparateRecord() = runBlocking {
        val dao = FakeIngredientDao(listOf(entity(id = 1L, unit = "Quả", quantity = 2.0)))
        val repo = IngredientRepository(dao)

        val resultId = repo.addIngredient(entity(unit = "Hộp", quantity = 1.0))

        assertEquals(2L, resultId)
        assertEquals(2, dao.items.size)
    }

    @Test
    fun multipleLegacyDuplicates_mergesAllAndDeletesExtras() = runBlocking {
        val dao = FakeIngredientDao(
            listOf(
                entity(id = 1L, quantity = 2.0, expiryDate = "30/12/2026", note = "Note 1"),
                entity(id = 2L, quantity = 3.0, expiryDate = "18/12/2026", note = null)
            )
        )
        val repo = IngredientRepository(dao)

        val resultId = repo.addIngredient(entity(quantity = 5.0, expiryDate = "", note = ""))

        assertEquals(1L, resultId)
        assertEquals(1, dao.items.size)
        val merged = dao.items.single()
        assertEquals(10.0, merged.quantity, 0.0001)
        assertEquals("18/12/2026", merged.expiryDate)
        assertEquals("Note 1", merged.note)
    }

    @Test
    fun insertOrUpdateFailure_returnsMinusOneInsteadOfFakeSuccess() = runBlocking {
        val insertFailRepo = IngredientRepository(FakeIngredientDao(forceInsertFail = true))
        assertEquals(-1L, insertFailRepo.addIngredient(entity()))

        val updateFailRepo = IngredientRepository(
            FakeIngredientDao(listOf(entity(id = 5L)), forceUpdateFail = true)
        )
        assertEquals(-1L, updateFailRepo.addIngredient(entity()))
    }

    @Test(expected = IllegalArgumentException::class)
    fun nonPositiveQuantity_throwsIllegalArgumentException() {
        runBlocking {
            IngredientRepository(FakeIngredientDao()).addIngredient(entity(quantity = 0.0))
        }
    }

    @Test
    fun updateIngredient_preservesIdAndCreatedAtAndUpdatesFields() = runBlocking {
        val dao = FakeIngredientDao(
            listOf(entity(id = 10L, ingredientId = "trung_ga", unit = "Quả", quantity = 3.0, expiryDate = "10/12/2026"))
        )
        val repo = IngredientRepository(dao)

        val updated = dao.items.single().copy(
            quantity = 5.0,
            unit = "Hộp",
            note = "Ngăn mát"
        )
        val rows = repo.updateIngredient(updated)

        assertEquals(1, rows)
        val saved = dao.items.single()
        assertEquals(10L, saved.id)
        assertEquals(100L, saved.createdAt)
        assertEquals(5.0, saved.quantity, 0.0001)
        assertEquals("Hộp", saved.unit)
        assertEquals("Ngăn mát", saved.note)
        assertTrue(saved.updatedAt > 100L)
    }

    @Test
    fun updateIngredient_nonExistentId_returnsZeroRows() = runBlocking {
        val dao = FakeIngredientDao(emptyList())
        val repo = IngredientRepository(dao)

        val rows = repo.updateIngredient(entity(id = 99L, quantity = 5.0))
        assertEquals(0, rows)
    }

    @Test(expected = IllegalStateException::class)
    fun updateIngredient_conflictsWithAnotherSameIngredientAndUnit_throwsConflict() {
        runBlocking {
            val dao = FakeIngredientDao(
                listOf(
                    entity(id = 1L, ingredientId = "trung_ga", nameVi = "Trứng gà", unit = "Quả", quantity = 3.0),
                    entity(id = 2L, ingredientId = "ca_chua", nameVi = "Cà chua", unit = "Quả", quantity = 2.0)
                )
            )
            val repo = IngredientRepository(dao)

            val editedRow2 = dao.items[1].copy(
                ingredientId = "trung_ga",
                NameVi = "Trứng gà",
                unit = "Quả"
            )
            repo.updateIngredient(editedRow2)
        }
    }

    @Test
    fun deleteIngredientById_existingReturnsOne_nonExistentReturnsZero() = runBlocking {
        val dao = FakeIngredientDao(listOf(entity(id = 7L)))
        val repo = IngredientRepository(dao)

        assertEquals(0, repo.deleteIngredientById(-1L))
        assertEquals(0, repo.deleteIngredientById(999L))
        assertEquals(1, dao.items.size)

        assertEquals(1, repo.deleteIngredientById(7L))
        assertEquals(0, dao.items.size)
        assertEquals(0, repo.deleteIngredientById(7L))
    }
}
