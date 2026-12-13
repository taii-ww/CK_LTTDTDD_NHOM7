package com.ute.cuuhotulanh.util

import com.google.gson.JsonParser
import java.util.Locale

data class ScanItem(val nameEn: String, val nameVi: String?, val expiry: String?)

fun parseScanResponse(text: String): List<ScanItem> {
    return try {
        val json = text.trim().removePrefix("```json").removePrefix("```").removeSuffix("```").trim()
        val items = JsonParser.parseString(json).asJsonObject.getAsJsonArray("items") ?: return emptyList()
        items.mapNotNull { element ->
            if (!element.isJsonObject) return@mapNotNull null
            val item = element.asJsonObject
            fun string(name: String): String? = item.get(name)?.takeIf { it.isJsonPrimitive && it.asJsonPrimitive.isString }?.asString?.trim()?.takeIf { it.isNotEmpty() }
            val name = string("name_en") ?: return@mapNotNull null
            ScanItem(name, string("name_vi"), string("expiry"))
        }.distinctBy { it.nameEn.lowercase(Locale.ROOT) }.take(8)
    } catch (_: Exception) {
        emptyList()
    }
}
