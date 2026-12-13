package com.ute.cuuhotulanh.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.ute.cuuhotulanh.util.SimpleDate
import com.ute.cuuhotulanh.util.Validators
import kotlinx.coroutines.flow.Flow
import java.util.Locale

@Dao
interface IngredientDao {
    @Query("SELECT * FROM fridge_ingredients" +
            " ORDER BY name_vi COLLATE NOCASE ASC")
    fun getAllIngredients(): Flow<List<IngredientEntity>>
    @Query("SELECT * FROM fridge_ingredients" +
            " WHERE id = :id" +
            " LIMIT 1")
    suspend fun getIngredientById(id: Long): IngredientEntity?
    @Query("SELECT * FROM fridge_ingredients" +
        " WHERE ingredient_id = :ingredientId" +
        " AND unit = :unit" + " AND expiry_date = :expiryDate" +
        " LIMIT 1")
    suspend fun getByIngredientUnitAndExpiry(ingredientId: String, unit: String, expiryDate: String): IngredientEntity?
    @Query(
        "SELECT * FROM fridge_ingredients " +
            "WHERE LOWER(TRIM(REPLACE(ingredient_id, ' ', '_'))) = :normalizedIngredientId " +
            "AND LOWER(TRIM(unit)) = :normalizedUnit " +
            "ORDER BY id ASC"
    )
    suspend fun getByNormalizedIngredientAndUnit(
        normalizedIngredientId: String,
        normalizedUnit: String
    ): List<IngredientEntity>
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIngredient(ingredient: IngredientEntity): Long
    @Update
    suspend fun updateIngredient(ingredient: IngredientEntity): Int
    @Delete
    suspend fun deleteIngredient(ingredient: IngredientEntity): Int
    @Delete
    suspend fun deleteIngredients(ingredients: List<IngredientEntity>): Int
    @Query("DELETE FROM fridge_ingredients" +
        " WHERE id = :id ")
    suspend fun deleteIngredientById(id: Long): Int

    @Transaction
    suspend fun addOrIncreaseIngredient(ingredient: IngredientEntity): Long {
        val normalizedId = normalizeIngredientId(ingredient.ingredientId)
        val normalizedUnit = normalizeUnit(ingredient.unit)
        if (normalizedId.isBlank() || normalizedUnit.isBlank()) return -1L
        if (!ingredient.quantity.isFinite() || ingredient.quantity <= 0.0) return -1L

        val now = System.currentTimeMillis()
        val incomingNote = ingredient.note?.trim()?.takeIf { it.isNotEmpty() }
        val normalizedIncomingExpiry = pickEarliestValidExpiryDate(listOf(ingredient.expiryDate))

        val existingList = getByNormalizedIngredientAndUnit(
            normalizedIngredientId = normalizedId,
            normalizedUnit = normalizedUnit.lowercase(Locale.ROOT)
        )

        if (existingList.isEmpty()) {
            val toInsert = ingredient.copy(
                ingredientId = normalizedId,
                NameVi = ingredient.NameVi.trim(),
                apiName = ingredient.apiName.trim(),
                category = ingredient.category.trim(),
                unit = normalizedUnit,
                expiryDate = normalizedIncomingExpiry,
                note = incomingNote,
                updatedAt = now
            )
            val insertedId = insertIngredient(toInsert)
            return if (insertedId > 0L) insertedId else -1L
        }

        val primary = existingList.first()
        val duplicates = existingList.drop(1)

        if (duplicates.isNotEmpty()) {
            val deletedCount = deleteIngredients(duplicates)
            if (deletedCount != duplicates.size) {
                throw IllegalStateException("Không thể gộp các bản ghi nguyên liệu trùng lặp")
            }
        }

        val mergedQuantity = existingList.sumOf { it.quantity } + ingredient.quantity
        val mergedExpiry = pickEarliestValidExpiryDate(
            existingList.map { it.expiryDate } + ingredient.expiryDate
        )
        val existingNote = existingList.asReversed()
            .firstNotNullOfOrNull { it.note?.trim()?.takeIf { n -> n.isNotEmpty() } }
        val mergedNote = incomingNote ?: existingNote

        val updatedIngredient = primary.copy(
            ingredientId = normalizedId,
            NameVi = primary.NameVi.trim().ifBlank { ingredient.NameVi.trim() },
            apiName = primary.apiName.trim().ifBlank { ingredient.apiName.trim() },
            category = primary.category.trim().ifBlank { ingredient.category.trim() },
            quantity = mergedQuantity,
            unit = primary.unit.trim().ifBlank { normalizedUnit },
            expiryDate = mergedExpiry,
            note = mergedNote,
            updatedAt = now
        )

        val updatedRows = updateIngredient(updatedIngredient)
        if (updatedRows <= 0) {
            throw IllegalStateException("Không thể cập nhật số lượng nguyên liệu")
        }
        return primary.id
    }

    @Transaction
    suspend fun updateIngredientSafely(ingredient: IngredientEntity): Int {
        val normalizedId = normalizeIngredientId(ingredient.ingredientId)
        val normalizedUnit = normalizeUnit(ingredient.unit)
        if (normalizedId.isBlank() || normalizedUnit.isBlank()) return 0
        if (!ingredient.quantity.isFinite() || ingredient.quantity <= 0.0) return 0

        val conflicts = getByNormalizedIngredientAndUnit(
            normalizedIngredientId = normalizedId,
            normalizedUnit = normalizedUnit.lowercase(Locale.ROOT)
        ).filter { it.id != ingredient.id }

        if (conflicts.isNotEmpty()) {
            throw IllegalStateException(
                "Nguyên liệu \"${ingredient.NameVi.trim()}\" ($normalizedUnit) đã tồn tại trong tủ lạnh"
            )
        }

        val normalizedEntity = ingredient.copy(
            ingredientId = normalizedId,
            NameVi = ingredient.NameVi.trim(),
            apiName = ingredient.apiName.trim(),
            category = ingredient.category.trim(),
            unit = normalizedUnit,
            expiryDate = pickEarliestValidExpiryDate(listOf(ingredient.expiryDate)),
            note = ingredient.note?.trim()?.takeIf { it.isNotEmpty() },
            updatedAt = System.currentTimeMillis()
        )
        return updateIngredient(normalizedEntity)
    }

    companion object {
        internal fun normalizeIngredientId(raw: String): String =
            raw.trim().lowercase(Locale.ROOT).replace(Regex("\\s+"), "_")

        internal fun normalizeUnit(raw: String): String = raw.trim()

        internal fun pickEarliestValidExpiryDate(dates: List<String?>): String {
            var earliest: SimpleDate? = null
            for (raw in dates) {
                val trimmed = raw?.trim().orEmpty()
                if (trimmed.isEmpty()) continue
                val parsed = Validators.parseFlexibleDate(trimmed) ?: continue
                if (earliest == null || parsed < earliest) {
                    earliest = parsed
                }
            }
            return earliest?.format().orEmpty()
        }
    }
}
