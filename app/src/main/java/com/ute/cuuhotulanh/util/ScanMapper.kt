package com.ute.cuuhotulanh.util

import java.util.Locale

data class ScanResult(val nameVi: String, val expiry: String?)

fun toScanResults(items: List<ScanItem>, toVietnamese: (String) -> String?): List<ScanResult> =
    items.mapNotNull { item ->
        val name = mapLabelsToIngredients(listOf(item.nameEn to 1f), toVietnamese = toVietnamese).firstOrNull()
            ?: item.nameVi?.trim()?.takeIf { it.isNotEmpty() }
        name?.let { ScanResult(it, item.expiry) }
    }.distinctBy { it.nameVi.lowercase(Locale.ROOT) }
