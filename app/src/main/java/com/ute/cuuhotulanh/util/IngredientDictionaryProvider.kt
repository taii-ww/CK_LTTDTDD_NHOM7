package com.ute.cuuhotulanh.util

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.nl.translate.TranslatorOptions
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull
import java.io.InputStreamReader
import java.util.concurrent.ConcurrentHashMap

object IngredientDictionaryProvider {

    private const val ASSET_FILE_NAME = "ingredients_vi_en.json"

    @Volatile
    private var cachedTranslator: IngredientTranslator? = null

    @Volatile
    private var mlKitTranslator: Translator? = null

    private val fallbackCache = ConcurrentHashMap<String, String>()

    fun init(context: Context): IngredientTranslator {
        cachedTranslator?.let { return it }
        return synchronized(this) {
            cachedTranslator?.let { return it }
            val loadedMap = loadDictionaryFromAssets(context.applicationContext)
            IngredientTranslator(loadedMap).also { cachedTranslator = it }
        }
    }

    fun get(context: Context): IngredientTranslator = cachedTranslator ?: init(context)

    private fun loadDictionaryFromAssets(context: Context): Map<String, String> {
        return try {
            context.assets.open(ASSET_FILE_NAME).use { inputStream ->
                InputStreamReader(inputStream, Charsets.UTF_8).use { reader ->
                    val mapType = object : TypeToken<Map<String, String>>() {}.type
                    Gson().fromJson<Map<String, String>>(reader, mapType) ?: emptyMap()
                }
            }
        } catch (e: Exception) {
            emptyMap()
        }
    }

    private fun getMlKitTranslator(): Translator {
        return mlKitTranslator ?: synchronized(this) {
            mlKitTranslator ?: Translation.getClient(
                TranslatorOptions.Builder()
                    .setSourceLanguage(TranslateLanguage.VIETNAMESE)
                    .setTargetLanguage(TranslateLanguage.ENGLISH)
                    .build()
            ).also { mlKitTranslator = it }
        }
    }

    suspend fun toApiName(context: Context, vietnameseName: String): String {
        val translator = get(context)
        translator.translate(vietnameseName)?.let { return it }

        val normalized = translator.normalize(vietnameseName)
        if (normalized.isEmpty()) return ""

        fallbackCache[normalized]?.let { return it }

        return try {
            val translated = withTimeoutOrNull(10000L) {
                val mlTranslator = getMlKitTranslator()
                val conditions = DownloadConditions.Builder().build()
                mlTranslator.downloadModelIfNeeded(conditions).await()
                mlTranslator.translate(vietnameseName).await()
            }
            if (!translated.isNullOrBlank()) {
                val cleaned = translated.trim().lowercase()
                fallbackCache[normalized] = cleaned
                cleaned
            } else {
                normalized
            }
        } catch (e: Exception) {
            normalized
        }
    }
}
