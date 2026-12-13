package com.ute.cuuhotulanh.worker

import androidx.work.ExistingPeriodicWorkPolicy
import com.ute.cuuhotulanh.MainActivity
import com.ute.cuuhotulanh.R
import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.util.ExpiryNotifier
import com.ute.cuuhotulanh.util.SimpleDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.util.Calendar
import java.util.concurrent.TimeUnit

class ExpiryNotificationTest {

    private val today = SimpleDate(day = 15, month = 6, year = 2026)

    // --- TC-F19-01 & TC-F19-05: Dựng nội dung thông báo bằng hàm thuần (tối đa 3 tên) ---

    @Test
    fun buildNotificationContent_oneToThreeItems_listsAllNames_tcF19_01() {
        val one = ExpiryCheckWorker.buildNotificationContent(listOf("Trứng"))
        assertNotNull(one)
        assertEquals("Nguyên liệu sắp hết hạn", one!!.title)
        assertEquals("Bạn có 1 nguyên liệu cần dùng sớm: Trứng", one.body)

        val three = ExpiryCheckWorker.buildNotificationContent(listOf("Trứng", "Cà chua", "Sữa tươi"))
        assertNotNull(three)
        assertEquals("Bạn có 3 nguyên liệu cần dùng sớm: Trứng, Cà chua, Sữa tươi", three!!.body)
    }

    @Test
    fun buildNotificationContent_moreThanThreeItems_capsAtThreeNamesAndShowsRemainder_tcF19_05() {
        val content = ExpiryCheckWorker.buildNotificationContent(
            listOf("Trứng", "Cà chua", "Sữa tươi", "Thịt gà", "Hành lá")
        )

        assertNotNull(content)
        assertEquals(
            "Bạn có 5 nguyên liệu cần dùng sớm: Trứng, Cà chua, Sữa tươi và 2 nguyên liệu khác",
            content!!.body
        )
        assertFalse(content.body.contains("Thịt gà"))
        assertFalse(content.body.contains("Hành lá"))
    }

    @Test
    fun buildNotificationContent_trimsBlanksAndDeduplicatesCaseInsensitive() {
        val content = ExpiryCheckWorker.buildNotificationContent(
            listOf("  Trứng  ", "trứng", "", "   ", "Cà chua")
        )

        assertNotNull(content)
        assertEquals("Bạn có 2 nguyên liệu cần dùng sớm: Trứng, Cà chua", content!!.body)
    }

    // --- BR-28 & TC-F19-04: Không có nguyên liệu sắp hết hạn -> trả null, không gửi thông báo ---

    @Test
    fun buildNotificationContent_emptyOrBlankList_returnsNull_br28_tcF19_04() {
        assertNull(ExpiryCheckWorker.buildNotificationContent(emptyList()))
        assertNull(ExpiryCheckWorker.buildNotificationContent(listOf("", "   ")))
    }

    // --- TC-F19-06: Lọc nguyên liệu có daysLeft <= 3 (bao gồm quá hạn < 0), sắp xếp gấp nhất lên đầu ---

    @Test
    fun daysUntilExpiry_computesExactDayDifferenceIncludingOverdueAndMonthBoundary() {
        assertEquals(-2L, ExpiryCheckWorker.daysUntilExpiry("13/06/2026", today))
        assertEquals(0L, ExpiryCheckWorker.daysUntilExpiry("15/06/2026", today))
        assertEquals(3L, ExpiryCheckWorker.daysUntilExpiry("18/06/2026", today))
        assertEquals(4L, ExpiryCheckWorker.daysUntilExpiry("19/06/2026", today))
        assertEquals(1L, ExpiryCheckWorker.daysUntilExpiry("1/7/2026", SimpleDate(30, 6, 2026)))
        assertNull(ExpiryCheckWorker.daysUntilExpiry(null, today))
        assertNull(ExpiryCheckWorker.daysUntilExpiry("", today))
        assertNull(ExpiryCheckWorker.daysUntilExpiry("invalid-date", today))
    }

    @Test
    fun filterExpiringIngredients_includesOverdueTo3DaysExcludes4PlusAndSortsUrgentFirst_tcF19_06() {
        val items = listOf(
            ingredient(1, "Thịt bò", "18/06/2026"),    // +3 ngày -> giữ
            ingredient(2, "Sữa tươi", "14/06/2026"),   // -1 ngày (quá hạn) -> giữ, ưu tiên đầu
            ingredient(3, "Cà rốt", "19/06/2026"),     // +4 ngày -> loại
            ingredient(4, "Trứng", "15/06/2026"),      // 0 ngày (hôm nay) -> giữ
            ingredient(5, "Cà chua", "17/06/2026"),    // +2 ngày -> giữ
            ingredient(6, "Gạo", null),                // không có HSD -> loại
            ingredient(7, "Muối", "30/06/2026")        // +15 ngày -> loại
        )

        val expiring = ExpiryCheckWorker.filterExpiringIngredients(items, today)

        assertEquals(listOf("Sữa tươi", "Trứng", "Cà chua", "Thịt bò"), expiring.map { it.NameVi })

        val content = ExpiryCheckWorker.buildNotificationContent(expiring.map { it.NameVi })
        assertNotNull(content)
        assertEquals(
            "Bạn có 4 nguyên liệu cần dùng sớm: Sữa tươi, Trứng, Cà chua và 1 nguyên liệu khác",
            content!!.body
        )
    }

    @Test
    fun filterExpiringIngredients_allSafeIngredients_returnsEmptyList_br28() {
        val safeItems = listOf(
            ingredient(1, "Cà rốt", "20/06/2026"),
            ingredient(2, "Khoai tây", "25/06/2026")
        )

        val expiring = ExpiryCheckWorker.filterExpiringIngredients(safeItems, today)
        assertTrue(expiring.isEmpty())
        assertNull(ExpiryCheckWorker.buildNotificationContent(expiring.map { it.NameVi }))
    }

    // --- TC-F19-07: Chống gửi trùng trong cùng 1 ngày qua lastNotifiedDay ---

    @Test
    fun shouldNotifyToday_preventsDuplicateNotificationSameDayAllowsNextDayAndForceDebug_tcF19_07() {
        val day1 = ExpiryCheckWorker.formatDayKey(SimpleDate(15, 6, 2026))
        val day2 = ExpiryCheckWorker.formatDayKey(SimpleDate(16, 6, 2026))

        assertEquals("2026-06-15", day1)
        assertTrue(ExpiryCheckWorker.shouldNotifyToday(lastNotifiedDay = null, todayKey = day1))
        assertFalse(ExpiryCheckWorker.shouldNotifyToday(lastNotifiedDay = day1, todayKey = day1))
        assertTrue(ExpiryCheckWorker.shouldNotifyToday(lastNotifiedDay = day1, todayKey = day2))
        assertTrue(
            ExpiryCheckWorker.shouldNotifyToday(
                lastNotifiedDay = day1,
                todayKey = day1,
                forceNotify = true
            )
        )
    }

    // --- TC-F19-03: Tính toán initialDelay tới ~08:00 và cấu hình PeriodicWorkRequest ---

    @Test
    fun calculateInitialDelayMillis_before8am_targetsSameDay8am_tcF19_03() {
        val now = calendarOf(2026, 6, 15, 6, 30, 0)

        val delayMs = ExpiryScheduler.calculateInitialDelayMillis(now)

        assertEquals(TimeUnit.MINUTES.toMillis(90), delayMs)
    }

    @Test
    fun calculateInitialDelayMillis_atOrAfter8am_targetsNextDay8am_tcF19_03() {
        val exact8am = calendarOf(2026, 6, 15, 8, 0, 0)
        assertEquals(
            TimeUnit.HOURS.toMillis(24),
            ExpiryScheduler.calculateInitialDelayMillis(exact8am)
        )

        val at930am = calendarOf(2026, 6, 15, 9, 30, 0)
        assertEquals(
            TimeUnit.HOURS.toMillis(22) + TimeUnit.MINUTES.toMillis(30),
            ExpiryScheduler.calculateInitialDelayMillis(at930am)
        )
    }

    @Test
    fun schedulerRequests_haveExpectedUniqueNameKeepPolicy24hIntervalAndDebugFlag_tcF19_03() {
        assertEquals("expiry_check", ExpiryScheduler.UNIQUE_WORK_NAME)
        assertEquals(ExistingPeriodicWorkPolicy.KEEP, ExpiryScheduler.UNIQUE_WORK_POLICY)

        val now = calendarOf(2026, 6, 15, 7, 0, 0)
        val periodic = ExpiryScheduler.buildPeriodicWorkRequest(now)
        assertEquals(TimeUnit.HOURS.toMillis(24), periodic.workSpec.intervalDuration)
        assertEquals(TimeUnit.HOURS.toMillis(1), periodic.workSpec.initialDelay)
        assertTrue(ExpiryScheduler.UNIQUE_WORK_NAME in periodic.tags)

        val debugRequest = ExpiryScheduler.buildImmediateDebugRequest(forceNotify = true)
        assertTrue(debugRequest.workSpec.input.getBoolean(ExpiryCheckWorker.KEY_FORCE_NOTIFY, false))
        assertTrue(ExpiryScheduler.DEBUG_WORK_NAME in debugRequest.tags)
    }

    // --- TC-F19-02 & TC-F19-08: Channel ID, quyền POST_NOTIFICATIONS và điều hướng open_tab=fridge ---

    @Test
    fun notifierConstantsAndMainActivityTabResolution_matchSpec_tcF19_02_08() {
        assertEquals("expiry_channel", ExpiryNotifier.CHANNEL_ID)
        assertEquals("open_tab", ExpiryNotifier.EXTRA_OPEN_TAB)
        assertEquals("fridge", ExpiryNotifier.TAB_FRIDGE)

        assertEquals(R.id.nav_fridge, MainActivity.resolveTabMenuId("fridge"))
        assertNull(MainActivity.resolveTabMenuId("home"))
        assertNull(MainActivity.resolveTabMenuId(null))

        val manifestFile = listOf(
            File("src/main/AndroidManifest.xml"),
            File("app/src/main/AndroidManifest.xml")
        ).firstOrNull { it.exists() }
        assertNotNull("Không tìm thấy AndroidManifest.xml", manifestFile)
        val manifestText = manifestFile!!.readText(Charsets.UTF_8)
        assertTrue(
            "AndroidManifest.xml phải khai báo quyền POST_NOTIFICATIONS",
            manifestText.contains("android.permission.POST_NOTIFICATIONS")
        )
    }

    private fun ingredient(id: Long, nameVi: String, expiryDate: String?) = IngredientEntity(
        id = id,
        ingredientId = "ing_$id",
        NameVi = nameVi,
        apiName = nameVi,
        category = "Rau củ",
        quantity = 1.0,
        unit = "Quả",
        expiryDate = expiryDate
    )

    private fun calendarOf(year: Int, month: Int, day: Int, hour: Int, minute: Int, second: Int): Calendar =
        Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, month - 1)
            set(Calendar.DAY_OF_MONTH, day)
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, second)
            set(Calendar.MILLISECOND, 0)
        }
}
