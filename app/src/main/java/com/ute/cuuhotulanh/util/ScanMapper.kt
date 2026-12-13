package com.ute.cuuhotulanh.util

import java.util.Locale

data class ScanResult(val nameVi: String, val expiry: String?, val nameEn: String)

fun toScanResults(items: List<ScanItem>, toVietnamese: (String) -> String?): List<ScanResult> =
    items.mapNotNull { item ->
        val name = item.nameVi?.trim()?.takeIf { it.isNotEmpty() }
            ?: mapLabelsToIngredients(listOf(item.nameEn to 1f), toVietnamese = toVietnamese).firstOrNull()
        name?.let { ScanResult(it, item.expiry, item.nameEn.trim().lowercase(Locale.ROOT)) }
    }.distinctBy { it.nameVi.lowercase(Locale.ROOT) }
