package com.ute.cuuhotulanh.util

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object IngredientTranslator {
    private var dictionary: Map<String, String>? = null

    private fun normalize(text: String): String {
        return text.trim().lowercase().replace(Regex("\\s+"), " ")
    }

    private fun loadDictionary(context: Context): Map<String, String> {
        dictionary?.let { return it }

        val map = mutableMapOf<String, String>()
        val jsonText = context.assets.open("ingredients.json")
            .bufferedReader()
            .use { it.readText() }
            .trim()

      if (jsonText.startsWith("[")) {
            val jsonArray = JSONArray(jsonText)
            for (i in 0 until jsonArray.length()) {
                val item = jsonArray.getJSONObject(i)
                val vi = item.optString("name_vi").trim()
                val en = item.optString("api_name").trim()
                if (vi.isNotEmpty() && en.isNotEmpty()) {
                    map[normalize(vi)] = en
                }
            }
        }

        dictionary = map
        return map
    }

    fun toApiName(context: Context, vietnameseName: String): String {
        val map = loadDictionary(context.applicationContext)
        return map[normalize(vietnameseName)] ?: normalize(vietnameseName)
    }
}