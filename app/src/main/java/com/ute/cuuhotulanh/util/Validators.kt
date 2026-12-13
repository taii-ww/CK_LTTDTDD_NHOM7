package com.ute.cuuhotulanh.util

import java.util.Calendar
import java.util.Locale

typealias ValidationRule = (String) -> String?

enum class ValidationMode {
    ADD,
    EDIT
}

data class SimpleDate(
    val day: Int,
    val month: Int,
    val year: Int
) : Comparable<SimpleDate> {

    override fun compareTo(other: SimpleDate): Int =
        compareValuesBy(this, other, SimpleDate::year, SimpleDate::month, SimpleDate::day)

    fun format(): String = String.format(Locale.US, "%02d/%02d/%04d", day, month, year)

    companion object {
        fun today(): SimpleDate {
            val calendar = Calendar.getInstance()
            return SimpleDate(
                day = calendar.get(Calendar.DAY_OF_MONTH),
                month = calendar.get(Calendar.MONTH) + 1,
                year = calendar.get(Calendar.YEAR)
            )
        }
    }
}

data class ValidationResult(
    val nameError: String? = null,
    val qtyError: String? = null,
    val dateError: String? = null
) {
    val isValid: Boolean
        get() = nameError == null && qtyError == null && dateError == null
}

object Validators {

    private val NAME_REGEX = Regex("^[\\p{L}][\\p{L} ]{1,49}$")
    private val INTEGER_REGEX = Regex("^-?\\d+$")
    private val DATE_REGEX = Regex("^(\\d{2})/(\\d{2})/(\\d{4})$")
    private val FLEXIBLE_DATE_REGEX = Regex("^(\\d{1,2})/(\\d{1,2})/(\\d{4})$")

    fun validateAll(input: String, rules: List<ValidationRule>): String? =
        rules.firstNotNullOfOrNull { rule -> rule(input) }

    fun validateName(input: String): String? {
        val value = input.trim()
        val rules: List<ValidationRule> = listOf(
            { s -> if (s.isBlank()) "Vui lòng nhập tên nguyên liệu" else null },
            { s -> if (s.length !in 2..50) "Tên nguyên liệu phải từ 2 đến 50 ký tự" else null },
            { s -> if (!NAME_REGEX.matches(s)) "Tên nguyên liệu chỉ được chứa chữ cái và khoảng trắng" else null }
        )
        return validateAll(value, rules)
    }

    fun validateQuantity(input: String): String? {
        val value = input.trim()
        val rules: List<ValidationRule> = listOf(
            { s -> if (s.isBlank()) "Vui lòng nhập số lượng" else null },
            { s ->
                val parsed = s.toIntOrNull()
                if (!INTEGER_REGEX.matches(s) || parsed == null) {
                    "Số lượng phải là số nguyên dương"
                } else {
                    null
                }
            },
            { s ->
                val parsed = s.toInt()
                if (parsed <= 0) "Số lượng phải lớn hơn 0" else null
            }
        )
        return validateAll(value, rules)
    }

    fun validateDate(
        input: String,
        today: SimpleDate = SimpleDate.today(),
        mode: ValidationMode = ValidationMode.ADD,
        originalDate: String? = null
    ): String? {
        val value = input.trim()
        val rules: List<ValidationRule> = listOf(
            { s -> if (s.isBlank()) "Vui lòng chọn ngày hết hạn" else null },
            { s -> if (!DATE_REGEX.matches(s)) "Ngày hết hạn phải có định dạng dd/MM/yyyy" else null },
            { s -> if (parseStrictDate(s) == null) "Ngày hết hạn không tồn tại" else null },
            { s ->
                val parsed = parseStrictDate(s)!!
                when (mode) {
                    ValidationMode.ADD -> {
                        if (parsed < today) "Ngày hết hạn không được ở trong quá khứ" else null
                    }
                    ValidationMode.EDIT -> {
                        val originalParsed = originalDate?.let { parseFlexibleDate(it) }
                        if (originalParsed != null && parsed < today && parsed != originalParsed) {
                            "Ngày hết hạn mới không được ở trong quá khứ"
                        } else {
                            null
                        }
                    }
                }
            }
        )
        return validateAll(value, rules)
    }

    fun validateIngredientForm(
        name: String,
        quantity: String,
        date: String,
        today: SimpleDate = SimpleDate.today(),
        mode: ValidationMode = ValidationMode.ADD,
        originalDate: String? = null
    ): ValidationResult = ValidationResult(
        nameError = validateName(name),
        qtyError = validateQuantity(quantity),
        dateError = validateDate(date, today, mode, originalDate)
    )

    fun parseStrictDate(input: String): SimpleDate? {
        val match = DATE_REGEX.matchEntire(input.trim()) ?: return null
        val day = match.groupValues[1].toIntOrNull() ?: return null
        val month = match.groupValues[2].toIntOrNull() ?: return null
        val year = match.groupValues[3].toIntOrNull() ?: return null
        return buildValidDate(day, month, year)
    }

    fun parseFlexibleDate(input: String): SimpleDate? {
        val match = FLEXIBLE_DATE_REGEX.matchEntire(input.trim()) ?: return null
        val day = match.groupValues[1].toIntOrNull() ?: return null
        val month = match.groupValues[2].toIntOrNull() ?: return null
        val year = match.groupValues[3].toIntOrNull() ?: return null
        return buildValidDate(day, month, year)
    }

    fun isLeapYear(year: Int): Boolean =
        (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)

    fun daysInMonth(month: Int, year: Int): Int = when (month) {
        1, 3, 5, 7, 8, 10, 12 -> 31
        4, 6, 9, 11 -> 30
        2 -> if (isLeapYear(year)) 29 else 28
        else -> 0
    }

    private fun buildValidDate(day: Int, month: Int, year: Int): SimpleDate? {
        if (year < 1 || month !in 1..12) return null
        val maxDay = daysInMonth(month, year)
        if (day !in 1..maxDay) return null
        return SimpleDate(day, month, year)
    }
}
