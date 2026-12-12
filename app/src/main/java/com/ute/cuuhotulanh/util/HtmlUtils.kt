package com.ute.cuuhotulanh.util

fun String.stripHtml(): String = this
    .replace(Regex("(?i)<br\\s*/?>|</p\\s*>|</li\\s*>"), "\n")
    .replace(Regex("<[^>]+>"), "")
    .replace("&nbsp;", " ")
    .replace("&quot;", "\"")
    .replace("&#39;", "'")
    .replace("&lt;", "<")
    .replace("&gt;", ">")
    .replace("&amp;", "&")
    .replace(Regex("[^\\S\\r\\n]+"), " ")
    .replace(Regex(" *\\r?\\n *"), "\n")
    .replace(Regex("\\n{2,}"), "\n")
    .trim()
