package com.ute.cuuhotulanh.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.ute.cuuhotulanh.data.local.AppDatabase
import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.util.ExpiryNotifier
import com.ute.cuuhotulanh.util.SimpleDate
import com.ute.cuuhotulanh.util.Validators
import kotlinx.coroutines.flow.first
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.TimeUnit

/**
 * Nội dung thông báo đã được dựng sẵn từ danh sách nguyên liệu sắp hết hạn.
 */
data class ExpiryNotificationContent(
    val title: String,
    val body: String
)

/**
 * Worker kiểm tra định kỳ các nguyên liệu sắp hết hạn hoặc đã quá hạn trong Room (F19).
 * - Lọc nguyên liệu có `daysLeft <= 3` (kể cả đã quá hạn `< 0`).
 * - Chống gửi nhiều hơn 1 lần/ngày bằng `lastNotifiedDay` trong SharedPreferences (TC-F19-07).
 * - Không có nguyên liệu thỏa điều kiện → trả `Result.success()` và không gửi thông báo (BR-28).
 */
class ExpiryCheckWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val forceNotify = inputData.getBoolean(KEY_FORCE_NOTIFY, false)
        val today = SimpleDate.today()
        val todayKey = formatDayKey(today)

        val prefs = applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val lastNotifiedDay = prefs.getString(KEY_LAST_NOTIFIED_DAY, null)

        if (!shouldNotifyToday(lastNotifiedDay, todayKey, forceNotify)) {
            return Result.success()
        }

        val allIngredients = AppDatabase.getDatabase(applicationContext)
            .ingredientDao()
            .getAllIngredients()
            .first()

        val expiringIngredients = filterExpiringIngredients(allIngredients, today)
        val content = buildNotificationContent(expiringIngredients.map { it.NameVi })
            ?: return Result.success()

        val sent = ExpiryNotifier.showExpiryNotification(
            context = applicationContext,
            title = content.title,
            message = content.body
        )

        if (sent && !forceNotify) {
            prefs.edit().putString(KEY_LAST_NOTIFIED_DAY, todayKey).apply()
        }

        return Result.success()
    }

    companion object {
        const val PREFS_NAME = "expiry_notification_prefs"
        const val KEY_LAST_NOTIFIED_DAY = "lastNotifiedDay"
        const val KEY_FORCE_NOTIFY = "force_notify"
        const val EXPIRING_THRESHOLD_DAYS = 3L
        const val MAX_DISPLAY_NAMES = 3
        const val DEFAULT_NOTIFICATION_TITLE = "Nguyên liệu sắp hết hạn"

        /**
         * Định dạng khóa ngày chuẩn `yyyy-MM-dd` để lưu vào `lastNotifiedDay`.
         */
        fun formatDayKey(date: SimpleDate = SimpleDate.today()): String =
            String.format(Locale.US, "%04d-%02d-%02d", date.year, date.month, date.day)

        /**
         * Kiểm tra có được phép gửi thông báo trong ngày [todayKey] hay không (TC-F19-07).
         * Nếu [forceNotify] = true (chế độ test/debug), bỏ qua giới hạn 1 lần/ngày.
         */
        fun shouldNotifyToday(
            lastNotifiedDay: String?,
            todayKey: String,
            forceNotify: Boolean = false
        ): Boolean = forceNotify || lastNotifiedDay != todayKey

        /**
         * Tính số ngày còn lại từ [today] đến [expiryDate] (định dạng `dd/MM/yyyy` hoặc `d/M/yyyy`).
         * Số âm nghĩa là đã quá hạn; trả về `null` nếu không có hoặc sai định dạng ngày.
         */
        fun daysUntilExpiry(
            expiryDate: String?,
            today: SimpleDate = SimpleDate.today()
        ): Long? {
            if (expiryDate.isNullOrBlank()) return null
            val parsed = Validators.parseFlexibleDate(expiryDate) ?: return null
            val utc = TimeZone.getTimeZone("UTC")
            val fromMillis = Calendar.getInstance(utc).apply {
                clear()
                set(today.year, today.month - 1, today.day, 0, 0, 0)
            }.timeInMillis
            val toMillis = Calendar.getInstance(utc).apply {
                clear()
                set(parsed.year, parsed.month - 1, parsed.day, 0, 0, 0)
            }.timeInMillis
            return TimeUnit.MILLISECONDS.toDays(toMillis - fromMillis)
        }

        /**
         * Lọc danh sách nguyên liệu có `daysLeft <= maxDaysLeft` (bao gồm cả đã quá hạn `daysLeft < 0`),
         * sắp xếp ưu tiên nguyên liệu gấp nhất (số ngày còn lại nhỏ nhất) lên đầu.
         */
        fun filterExpiringIngredients(
            ingredients: List<IngredientEntity>,
            today: SimpleDate = SimpleDate.today(),
            maxDaysLeft: Long = EXPIRING_THRESHOLD_DAYS
        ): List<IngredientEntity> {
            return ingredients
                .mapNotNull { entity ->
                    val daysLeft = daysUntilExpiry(entity.expiryDate, today)
                    if (daysLeft != null && daysLeft <= maxDaysLeft) {
                        entity to daysLeft
                    } else {
                        null
                    }
                }
                .sortedWith(
                    compareBy<Pair<IngredientEntity, Long>> { it.second }
                        .thenBy { it.first.NameVi.lowercase(Locale.ROOT) }
                )
                .map { it.first }
        }

        /**
         * Hàm thuần dựng nội dung thông báo hiển thị tối đa [maxNames] = 3 tên nguyên liệu.
         * Trả về `null` nếu không có nguyên liệu hợp lệ nào (BR-28: không gửi thông báo).
         */
        fun buildNotificationContent(
            expiringNames: List<String>,
            maxNames: Int = MAX_DISPLAY_NAMES
        ): ExpiryNotificationContent? {
            val cleanedNames = expiringNames
                .map { it.trim() }
                .filter { it.isNotEmpty() }
                .distinctBy { it.lowercase(Locale.ROOT) }

            if (cleanedNames.isEmpty()) return null

            val limit = maxNames.coerceAtLeast(1)
            val displayed = cleanedNames.take(limit).joinToString(", ")
            val remainingCount = cleanedNames.size - limit

            val body = if (remainingCount > 0) {
                "Bạn có ${cleanedNames.size} nguyên liệu cần dùng sớm: $displayed và $remainingCount nguyên liệu khác"
            } else {
                "Bạn có ${cleanedNames.size} nguyên liệu cần dùng sớm: $displayed"
            }

            return ExpiryNotificationContent(
                title = DEFAULT_NOTIFICATION_TITLE,
                body = body
            )
        }
    }
}
