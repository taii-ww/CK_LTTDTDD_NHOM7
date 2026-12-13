package com.ute.cuuhotulanh

import android.app.Application
import com.ute.cuuhotulanh.util.ExpiryNotifier
import com.ute.cuuhotulanh.util.IngredientDictionaryProvider
import com.ute.cuuhotulanh.worker.ExpiryScheduler

class CuuHoTuLanhApp : Application() {
    override fun onCreate() {
        super.onCreate()
        IngredientDictionaryProvider.init(this)
        ExpiryNotifier.ensureChannel(this)
        ExpiryScheduler.scheduleDailyCheck(this)
    }
}
