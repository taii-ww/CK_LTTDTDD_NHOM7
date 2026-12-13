package com.ute.cuuhotulanh

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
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
import com.ute.cuuhotulanh.worker.ExpiryScheduler

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var currentTab = R.id.nav_home
    private var syncingTab = false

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

        currentTab = savedInstanceState?.getInt("current_tab", R.id.nav_home) ?: R.id.nav_home
        supportFragmentManager.addOnBackStackChangedListener { syncSelectedTab() }
        binding.bottomNav.setOnItemSelectedListener { item ->
            if (syncingTab) true else selectTab(item.itemId)
        }
        binding.bottomNav.setOnItemReselectedListener { item ->
            if (!syncingTab) selectTab(item.itemId)
        }
        syncSelectedTab()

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
        selectTab(tabMenuId)
        syncingTab = true
        binding.bottomNav.selectedItemId = tabMenuId
        syncingTab = false
        return true
    }

    private fun requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !ExpiryNotifier.hasNotificationPermission(this)
        ) {
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("current_tab", currentTab)
        super.onSaveInstanceState(outState)
    }

    private fun selectTab(tab: Int): Boolean {
        val fragment = when (tab) {
            R.id.nav_home -> HomeFragment()
            R.id.nav_fridge -> FridgeFragment()
            R.id.nav_favorite -> FavoritesFragment()
            else -> return false
        }
        val manager = supportFragmentManager
        if (tab == currentTab && manager.backStackEntryCount == 0 &&
            manager.findFragmentById(R.id.fragment_container)?.javaClass == fragment.javaClass) return true
        manager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        currentTab = tab
        showFragment(fragment)
        return true
    }

    private fun syncSelectedTab() {
        when (supportFragmentManager.findFragmentById(R.id.fragment_container)) {
            is HomeFragment -> currentTab = R.id.nav_home
            is FridgeFragment -> currentTab = R.id.nav_fridge
            is FavoritesFragment -> currentTab = R.id.nav_favorite
        }
        if (binding.bottomNav.selectedItemId != currentTab) {
            syncingTab = true
            try {
                binding.bottomNav.selectedItemId = currentTab
            } finally {
                syncingTab = false
            }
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
