package com.ute.cuuhotulanh.util

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.ute.cuuhotulanh.MainActivity
import com.ute.cuuhotulanh.R

/**
 * Tiện ích tạo NotificationChannel và gửi thông báo nhắc nguyên liệu sắp hết hạn (F19).
 */
object ExpiryNotifier {

    const val CHANNEL_ID = "expiry_channel"
    const val CHANNEL_NAME = "Cảnh báo hết hạn nguyên liệu"
    const val CHANNEL_DESCRIPTION = "Thông báo nhắc dùng sớm các nguyên liệu sắp hoặc đã hết hạn trong tủ lạnh"
    const val NOTIFICATION_ID = 1001

    const val EXTRA_OPEN_TAB = "open_tab"
    const val TAB_FRIDGE = "fridge"

    /**
     * Đảm bảo kênh thông báo [CHANNEL_ID] đã được đăng ký trên Android 8.0+ (API 26+).
     */
    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
        val channel = NotificationChannel(
            CHANNEL_ID,
            CHANNEL_NAME,
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = CHANNEL_DESCRIPTION
        }
        manager.createNotificationChannel(channel)
    }

    /**
     * Kiểm tra ứng dụng đã có quyền POST_NOTIFICATIONS hay chưa (bắt buộc từ Android 13 / API 33+).
     */
    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    /**
     * Tạo Intent mở [MainActivity] kèm extra `open_tab = "fridge"`.
     */
    fun buildOpenFridgeIntent(context: Context): Intent {
        return Intent(context, MainActivity::class.java).apply {
            putExtra(EXTRA_OPEN_TAB, TAB_FRIDGE)
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
    }

    /**
     * Hiển thị thông báo cảnh báo hết hạn. Tự động kiểm tra quyền POST_NOTIFICATIONS
     * trước khi gọi notify(); trả về true nếu đã gửi thành công, false nếu thiếu quyền.
     */
    @SuppressLint("MissingPermission")
    fun showExpiryNotification(
        context: Context,
        title: String,
        message: String
    ): Boolean {
        if (!hasNotificationPermission(context)) {
            return false
        }

        ensureChannel(context)

        val openIntent = buildOpenFridgeIntent(context)
        val pendingIntent = PendingIntent.getActivity(
            context,
            NOTIFICATION_ID,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_fridge)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        return try {
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
            true
        } catch (_: SecurityException) {
            false
        }
    }
}
