package com.ute.cuuhotulanh.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidatorsTest {

    private val today = SimpleDate(day = 15, month = 6, year = 2026)

    // --- validateName (BR-14) ---

    @Test
    fun validateName_validVietnameseWithSpaces_returnsNull() {
        assertNull(Validators.validateName("Trứng gà ta"))
        assertNull(Validators.validateName("Cà chua bi"))
        assertNull(Validators.validateName("Ôi")) // đúng 2 ký tự
        assertNull(Validators.validateName("a".repeat(50))) // đúng 50 ký tự
    }

    @Test
    fun validateName_blankOrEmpty_returnsError() {
        assertNotNull(Validators.validateName(""))
        assertNotNull(Validators.validateName("   "))
    }

    @Test
    fun validateName_tooShortOrTooLong_returnsError() {
        assertNotNull(Validators.validateName("A"))
        assertNotNull(Validators.validateName("A "))
        assertNotNull(Validators.validateName("a".repeat(51)))
    }

    @Test
    fun validateName_containsDigitsOrSpecialChars_returnsError() {
        assertNotNull(Validators.validateName("Trứng 123"))
        assertNotNull(Validators.validateName("Cà@chua"))
        assertNotNull(Validators.validateName("Thịt_gà"))
    }

    // --- validateQuantity (BR-16) ---

    @Test
    fun validateQuantity_positiveInteger_returnsNull() {
        assertNull(Validators.validateQuantity("1"))
        assertNull(Validators.validateQuantity("350"))
    }

    @Test
    fun validateQuantity_blankZeroNegativeOrDecimal_returnsError() {
        assertNotNull(Validators.validateQuantity(""))
        assertNotNull(Validators.validateQuantity("0"))
        assertNotNull(Validators.validateQuantity("-5"))
        assertNotNull(Validators.validateQuantity("1.5"))
        assertNotNull(Validators.validateQuantity("1,5"))
        assertNotNull(Validators.validateQuantity("abc"))
    }

    // --- validateDate (BR-15) ---

    @Test
    fun validateDate_todayAndFutureInAddMode_returnsNull() {
        assertNull(Validators.validateDate("15/06/2026", today, ValidationMode.ADD))
        assertNull(Validators.validateDate("20/06/2026", today, ValidationMode.ADD))
    }

    @Test
    fun validateDate_pastDateInAddMode_returnsError() {
        assertNotNull(Validators.validateDate("14/06/2026", today, ValidationMode.ADD))
        assertNotNull(Validators.validateDate("01/01/2025", today, ValidationMode.ADD))
    }

    @Test
    fun validateDate_invalidFormatOrBlank_returnsError() {
        assertNotNull(Validators.validateDate("", today, ValidationMode.ADD))
        assertNotNull(Validators.validateDate("5/6/2026", today, ValidationMode.ADD))
        assertNotNull(Validators.validateDate("2026-06-20", today, ValidationMode.ADD))
        assertNotNull(Validators.validateDate("aa/bb/cccc", today, ValidationMode.ADD))
    }

    @Test
    fun validateDate_nonExistentCalendarDates_returnsError() {
        assertNotNull(Validators.validateDate("31/02/2027", today, ValidationMode.ADD))
        assertNotNull(Validators.validateDate("31/04/2027", today, ValidationMode.ADD))
        assertNotNull(Validators.validateDate("15/13/2027", today, ValidationMode.ADD))
        assertNotNull(Validators.validateDate("00/07/2026", today, ValidationMode.ADD))
    }

    @Test
    fun validateDate_leapYearFeb29_handlesLeapAndNonLeapCorrectly() {
        val beforeLeap2028 = SimpleDate(day = 1, month = 1, year = 2028)
        assertNull(Validators.validateDate("29/02/2028", beforeLeap2028, ValidationMode.ADD))

        val before2027 = SimpleDate(day = 1, month = 1, year = 2027)
        assertNotNull(Validators.validateDate("29/02/2027", before2027, ValidationMode.ADD))

        assertTrue(Validators.isLeapYear(2000))
        assertTrue(Validators.isLeapYear(2024))
        assertFalse(Validators.isLeapYear(1900))
        assertFalse(Validators.isLeapYear(2025))
    }

    @Test
    fun validateDate_editModeAllowsKeepingOldPastDate_rejectsNewPastDate() {
        // Cho phép giữ ngày cũ trong chế độ sửa
        assertNull(Validators.validateDate("01/05/2026", today, ValidationMode.EDIT))
        assertNull(
            Validators.validateDate(
                input = "01/05/2026",
                today = today,
                mode = ValidationMode.EDIT,
                originalDate = "01/05/2026"
            )
        )
        // Nếu đổi sang một ngày quá khứ khác ngày cũ -> báo lỗi
        assertNotNull(
            Validators.validateDate(
                input = "02/05/2026",
                today = today,
                mode = ValidationMode.EDIT,
                originalDate = "01/05/2026"
            )
        )
        // Ngày không tồn tại vẫn bị chặn kể cả ở chế độ sửa
        assertNotNull(Validators.validateDate("31/02/2026", today, ValidationMode.EDIT))
    }

    // --- validateAll & ValidationResult ---

    @Test
    fun validateAll_returnsFirstMatchingError() {
        val rules: List<ValidationRule> = listOf(
            { if (it.isBlank()) "Lỗi 1" else null },
            { if (it.length < 3) "Lỗi 2" else null }
        )
        assertEquals("Lỗi 1", Validators.validateAll("", rules))
        assertEquals("Lỗi 2", Validators.validateAll("ab", rules))
        assertNull(Validators.validateAll("abc", rules))
    }

    @Test
    fun validateIngredientForm_populatesValidationResultFields() {
        val invalidResult = Validators.validateIngredientForm(
            name = "",
            quantity = "0",
            date = "31/02/2026",
            today = today
        )
        assertFalse(invalidResult.isValid)
        assertNotNull(invalidResult.nameError)
        assertNotNull(invalidResult.qtyError)
        assertNotNull(invalidResult.dateError)

        val validResult = Validators.validateIngredientForm(
            name = "Thịt gà",
            quantity = "350",
            date = "20/06/2026",
            today = today
        )
        assertTrue(validResult.isValid)
        assertNull(validResult.nameError)
        assertNull(validResult.qtyError)
        assertNull(validResult.dateError)
    }
}
