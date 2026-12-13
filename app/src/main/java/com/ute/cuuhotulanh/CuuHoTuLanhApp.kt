package com.ute.cuuhotulanh

import android.app.Application
import com.ute.cuuhotulanh.util.IngredientDictionaryProvider

class CuuHoTuLanhApp : Application() {
    override fun onCreate() {
        super.onCreate()
        IngredientDictionaryProvider.init(this)
    }
}
