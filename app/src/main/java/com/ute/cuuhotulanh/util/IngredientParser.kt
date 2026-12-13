package com.ute.cuuhotulanh.util

import java.util.Locale

enum class IngredientUnit(val displayName: String) {
    QUA("Quả"),
    GRAM("Gram"),
    KG("Kg"),
    LIT("Lít"),
    ML("Ml"),
    HOP("Hộp"),
    BO("Bó"),
    CU("Củ");

    companion object {
        fun displayNames(): List<String> = entries.map { it.displayName }

        fun fromDisplayName(name: String): IngredientUnit? =
            entries.firstOrNull { it.displayName.equals(name.trim(), ignoreCase = true) }
    }
}

data class ParsedIngredient(
    val quantity: Double,
    val unit: IngredientUnit,
    val name: String
) {
    val formattedQuantity: String
        get() = if (quantity % 1.0 == 0.0) {
            quantity.toInt().toString()
        } else {
            quantity.toString()
        }
}

object IngredientParser {

    private val WITH_UNIT_REGEX = Regex("^(\\d+(?:[.,]\\d+)?)\\s*([\\p{L}]+)\\s+(.+)$")
    private val WITHOUT_UNIT_REGEX = Regex("^(\\d+(?:[.,]\\d+)?)\\s+(.+)$")
    private val MULTI_SPACE_REGEX = Regex("\\s+")

    private val UNIT_MAP: Map<String, IngredientUnit> = mapOf(
        "quả" to IngredientUnit.QUA,
        "qua" to IngredientUnit.QUA,
        "trái" to IngredientUnit.QUA,
        "trai" to IngredientUnit.QUA,
        "cái" to IngredientUnit.QUA,
        "cai" to IngredientUnit.QUA,
        "g" to IngredientUnit.GRAM,
        "gr" to IngredientUnit.GRAM,
        "gram" to IngredientUnit.GRAM,
        "gam" to IngredientUnit.GRAM,
        "kg" to IngredientUnit.KG,
        "kilogram" to IngredientUnit.KG,
        "kilogam" to IngredientUnit.KG,
        "ký" to IngredientUnit.KG,
        "ky" to IngredientUnit.KG,
        "kí" to IngredientUnit.KG,
        "ki" to IngredientUnit.KG,
        "l" to IngredientUnit.LIT,
        "lít" to IngredientUnit.LIT,
        "lit" to IngredientUnit.LIT,
        "liter" to IngredientUnit.LIT,
        "ml" to IngredientUnit.ML,
        "mililit" to IngredientUnit.ML,
        "mililít" to IngredientUnit.ML,
        "hộp" to IngredientUnit.HOP,
        "hop" to IngredientUnit.HOP,
        "bó" to IngredientUnit.BO,
        "bo" to IngredientUnit.BO,
        "củ" to IngredientUnit.CU,
        "cu" to IngredientUnit.CU
    )

    fun mapUnit(symbol: String): IngredientUnit? =
        UNIT_MAP[symbol.trim().lowercase(Locale.ROOT)]

    fun parse(input: String): ParsedIngredient? {
        val normalized = input.trim().replace(MULTI_SPACE_REGEX, " ")
        if (normalized.isEmpty()) return null

        val withUnitMatch = WITH_UNIT_REGEX.matchEntire(normalized)
        if (withUnitMatch != null) {
            val quantity = parseQuantity(withUnitMatch.groupValues[1]) ?: return null
            val unitToken = withUnitMatch.groupValues[2]
            val mappedUnit = mapUnit(unitToken)
            val restName = withUnitMatch.groupValues[3].trim()

            if (mappedUnit != null) {
                if (restName.isBlank() || !restName.any { it.isLetter() }) return null
                return ParsedIngredient(
                    quantity = quantity,
                    unit = mappedUnit,
                    name = restName
                )
            }
        }

        val withoutUnitMatch = WITHOUT_UNIT_REGEX.matchEntire(normalized) ?: return null
        val quantity = parseQuantity(withoutUnitMatch.groupValues[1]) ?: return null
        val namePart = withoutUnitMatch.groupValues[2].trim()

        if (namePart.isBlank() || mapUnit(namePart) != null || !namePart.any { it.isLetter() }) return null

        return ParsedIngredient(
            quantity = quantity,
            unit = IngredientUnit.QUA,
            name = namePart
        )
    }

    private fun parseQuantity(raw: String): Double? {
        val value = raw.replace(',', '.').toDoubleOrNull() ?: return null
        return if (value > 0.0) value else null
    }
}
