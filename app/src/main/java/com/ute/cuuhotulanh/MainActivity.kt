package com.ute.cuuhotulanh

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.ute.cuuhotulanh.databinding.ActivityMainBinding
import com.ute.cuuhotulanh.ui.FavoritesFragment
import com.ute.cuuhotulanh.ui.fridge.FridgeFragment
import com.ute.cuuhotulanh.ui.home.HomeFragment
import com.ute.cuuhotulanh.util.ExpiryNotifier
import com.ute.cuuhotulanh.util.toast
import com.ute.cuuhotulanh.worker.ExpiryScheduler

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    /**
     * Trình xin quyền POST_NOTIFICATIONS trên Android 13+ (TC-F19-02).
     * Nếu người dùng từ chối, ứng dụng vẫn tiếp tục hoạt động bình thường không crash.
     */
    private val notificationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { _ -> }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = true
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        ViewCompat.setOnApplyWindowInsetsListener(binding.bottomNav) { _, insets -> insets }

        binding.bottomNav.setOnItemSelectedListener { item ->
            supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
            when (item.itemId) {
                R.id.nav_home -> showFragment(HomeFragment())
                R.id.nav_fridge -> showFragment(FridgeFragment())
                R.id.nav_favorite -> showFragment(FavoritesFragment())
                else -> return@setOnItemSelectedListener false
            }
            true
        }

        setupDebugExpiryTrigger()

        val openedFromNotification = handleOpenTabIntent(intent)
        if (savedInstanceState == null && !openedFromNotification) {
            showFragment(HomeFragment())
        }

        ExpiryScheduler.scheduleDailyCheck(this)
        requestNotificationPermissionIfNeeded()
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleOpenTabIntent(intent)
    }

    /**
     * Xử lý extra `open_tab` từ PendingIntent thông báo hết hạn.
     * Trả về true nếu đã tự động chuyển tab (ví dụ `open_tab = "fridge"`).
     */
    private fun handleOpenTabIntent(targetIntent: Intent?): Boolean {
        val openTab = targetIntent?.getStringExtra(ExpiryNotifier.EXTRA_OPEN_TAB)
        val tabMenuId = resolveTabMenuId(openTab) ?: return false

        targetIntent?.removeExtra(ExpiryNotifier.EXTRA_OPEN_TAB)
        supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)

        if (binding.bottomNav.selectedItemId == tabMenuId) {
            showFragment(FridgeFragment())
        } else {
            binding.bottomNav.selectedItemId = tabMenuId
        }
        return true
    }

    private fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !ExpiryNotifier.hasNotificationPermission(this)
        ) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    /**
     * Chế độ debug: nhấn giữ tab "Tủ lạnh" để chạy ngay OneTimeWorkRequest kiểm tra hết hạn.
     */
    private fun setupDebugExpiryTrigger() {
        if (!BuildConfig.DEBUG) return
        binding.bottomNav.findViewById<View>(R.id.nav_fridge)?.setOnLongClickListener {
            ExpiryScheduler.runNowForDebug(this, forceNotify = true)
            toast("Đang kiểm tra nguyên liệu sắp hết hạn (Debug)...")
            true
        }
    }

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    companion object {
        /**
         * Ánh xạ giá trị extra `open_tab` sang ID tab trên BottomNavigationView.
         */
        fun resolveTabMenuId(openTab: String?): Int? = when (openTab) {
            ExpiryNotifier.TAB_FRIDGE -> R.id.nav_fridge
            else -> null
        }
    }
}
