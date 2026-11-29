package com.ute.cuuhotulanh.util

import android.content.Context
import com.google.mlkit.nl.translate.Translator
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions
import org.json.JSONArray
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull
import org.json.JSONObject

object IngredientTranslator {
    private var dictionary: MutableMap<String, String>? = null
    private var translator: Translator? = null
    private fun normalize(text: String): String {
        return text.trim().lowercase().replace(Regex("\\s+"), " ")
    }

    private fun loadDictionary(context: Context): MutableMap<String, String> {
        dictionary?.let { return it }
        val map = mutableMapOf<String, String>()
        try {
            val jsonText = context.assets.open("ingredients.json")
                .bufferedReader()
                .use { it.readText() }
                .trim()

            if (jsonText.startsWith("[")) {
                val jsonArray = JSONArray(jsonText)
                for (i in 0 until jsonArray.length()) {
                    val item = jsonArray.getJSONObject(i)
                    val vi = item.optString("nameVi").trim()
                    val en = item.optString("apiName").trim()
                    if (vi.isNotEmpty() && en.isNotEmpty()) {
                        map[normalize(vi)] = en
                    }
                }
            }
        }catch (e: Exception) {
                e.printStackTrace()
            }
            dictionary = map
            return map
    }

    private fun getTranslator(): Translator {
        return translator ?: Translation.getClient(TranslatorOptions.Builder()
                .setSourceLanguage(TranslateLanguage.VIETNAMESE)
                .setTargetLanguage(TranslateLanguage.ENGLISH)
                .build()
        ).also { translator = it }
    }
    suspend fun toApiName(context: Context, vietnameseName: String): String {
        val normalized = normalize(vietnameseName)
        val map = loadDictionary(context.applicationContext)

        val fromJson = map[normalize(vietnameseName)]
        if (!fromJson.isNullOrEmpty()) {
            return fromJson
        }
        return try {
            val translated = withTimeoutOrNull(10000L) {
                val mlTranslator = getTranslator()
                val conditions = DownloadConditions.Builder().build()
                mlTranslator.downloadModelIfNeeded(conditions).await()
                mlTranslator.translate(vietnameseName).await()
            }
            if (!translated.isNullOrBlank()) {
                val result = normalize(translated)
                map[normalized] = result
                result
            } else {
                normalized
            }
        } catch (e: Exception) {
            normalized
        }
    }
}