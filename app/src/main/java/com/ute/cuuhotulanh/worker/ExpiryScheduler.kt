package com.ute.cuuhotulanh.worker

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequest
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import java.util.Calendar
import java.util.concurrent.TimeUnit

/**
 * Lên lịch chạy [ExpiryCheckWorker] định kỳ 24 giờ quanh 08:00 sáng mỗi ngày
 * và hỗ trợ chạy ngay bằng OneTimeWorkRequest khi debug/test (F19, TC-F19-03).
 */
object ExpiryScheduler {

    const val UNIQUE_WORK_NAME = "expiry_check"
    const val DEBUG_WORK_NAME = "expiry_check_debug"
    const val REPEAT_INTERVAL_HOURS = 24L
    const val TARGET_HOUR = 8
    const val TARGET_MINUTE = 0

    val UNIQUE_WORK_POLICY: ExistingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP

    /**
     * Tính thời gian trễ ban đầu (`initialDelay`) tính bằng mili-giây từ [now]
     * tới mốc [targetHour]:[targetMinute] tiếp theo (mặc định 08:00 sáng).
     */
    fun calculateInitialDelayMillis(
        now: Calendar = Calendar.getInstance(),
        targetHour: Int = TARGET_HOUR,
        targetMinute: Int = TARGET_MINUTE
    ): Long {
        val nextRun = (now.clone() as Calendar).apply {
            set(Calendar.HOUR_OF_DAY, targetHour)
            set(Calendar.MINUTE, targetMinute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        if (!nextRun.after(now)) {
            nextRun.add(Calendar.DAY_OF_YEAR, 1)
        }
        return (nextRun.timeInMillis - now.timeInMillis).coerceAtLeast(0L)
    }

    /**
     * Tạo [PeriodicWorkRequest] chu kỳ 24 giờ với `initialDelay` hướng tới ~08:00 sáng.
     */
    fun buildPeriodicWorkRequest(now: Calendar = Calendar.getInstance()): PeriodicWorkRequest {
        val initialDelayMs = calculateInitialDelayMillis(now)
        return PeriodicWorkRequestBuilder<ExpiryCheckWorker>(
            REPEAT_INTERVAL_HOURS,
            TimeUnit.HOURS
        )
            .setInitialDelay(initialDelayMs, TimeUnit.MILLISECONDS)
            .addTag(UNIQUE_WORK_NAME)
            .build()
    }

    /**
     * Tạo [OneTimeWorkRequest] chạy ngay lập tức phục vụ debug/test.
     */
    fun buildImmediateDebugRequest(forceNotify: Boolean = true): OneTimeWorkRequest {
        return OneTimeWorkRequestBuilder<ExpiryCheckWorker>()
            .setInputData(workDataOf(ExpiryCheckWorker.KEY_FORCE_NOTIFY to forceNotify))
            .addTag(DEBUG_WORK_NAME)
            .build()
    }

    /**
     * Đăng ký lịch kiểm tra định kỳ với [ExistingPeriodicWorkPolicy.KEEP]
     * để gọi lại nhiều lần cũng không tạo công việc trùng lặp (TC-F19-03).
     */
    fun scheduleDailyCheck(context: Context) {
        val request = buildPeriodicWorkRequest()
        WorkManager.getInstance(context.applicationContext).enqueueUniquePeriodicWork(
            UNIQUE_WORK_NAME,
            UNIQUE_WORK_POLICY,
            request
        )
    }

    /**
     * Kích hoạt chạy kiểm tra ngay lập tức bằng [OneTimeWorkRequest] (dùng cho debug/test).
     */
    fun runNowForDebug(context: Context, forceNotify: Boolean = true) {
        val request = buildImmediateDebugRequest(forceNotify)
        WorkManager.getInstance(context.applicationContext).enqueueUniqueWork(
            DEBUG_WORK_NAME,
            ExistingWorkPolicy.REPLACE,
            request
        )
    }
}
