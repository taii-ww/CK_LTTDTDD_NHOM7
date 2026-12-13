package com.ute.cuuhotulanh.util

import java.text.Normalizer
import java.util.Locale

class IngredientTranslator(
    dictionary: Map<String, String>
) {

    private val viToEn: Map<String, String>
    private val enToVi: Map<String, String>
    private val sortedKeys: List<String>

    init {
        val normalizedViToEn = LinkedHashMap<String, String>()
        val reverseEnToVi = LinkedHashMap<String, String>()

        for ((rawKey, rawValue) in dictionary) {
            val normalizedKey = normalize(rawKey)
            val normalizedValue = normalizeEnglish(rawValue)
            if (normalizedKey.isNotEmpty() && normalizedValue.isNotEmpty()) {
                normalizedViToEn.putIfAbsent(normalizedKey, normalizedValue)
                reverseEnToVi.putIfAbsent(normalizedValue, normalizedKey)
            }
        }

        viToEn = normalizedViToEn
        enToVi = reverseEnToVi
        sortedKeys = normalizedViToEn.keys.sorted()
    }

    fun size(): Int = viToEn.size

    fun allKeys(): List<String> = sortedKeys

    fun normalize(name: String): String = Companion.normalize(name)

    fun translate(name: String): String? {
        val normalized = normalize(name)
        if (normalized.isEmpty()) return null
        return viToEn[normalized]
    }

    fun toVietnamese(en: String): String? {
        val key = normalizeEnglish(en)
        if (key.isEmpty()) return null

        enToVi[key]?.let { return it }
        if (key.endsWith("es") && key.length > 2) {
            enToVi[key.dropLast(2)]?.let { return it }
        }
        if (key.endsWith("s") && key.length > 1) {
            enToVi[key.dropLast(1)]?.let { return it }
        }
        return null
    }

    fun translateAll(
        names: List<String>,
        onUnknown: (String) -> Unit = {}
    ): List<String> = buildList {
        for (name in names) {
            val translated = translate(name)
            if (translated != null) {
                add(translated)
            } else {
                onUnknown(name)
            }
        }
    }

    fun suggest(query: String, maxResults: Int = DEFAULT_SUGGESTION_LIMIT): List<String> {
        if (maxResults <= 0) return emptyList()
        val prefix = stripForPrefix(query)
        if (prefix.isEmpty()) return emptyList()

        return sortedKeys
            .asSequence()
            .filter { it.startsWith(prefix) }
            .sortedWith(compareBy<String>({ it != prefix }, { it.length }, { it }))
            .take(maxResults)
            .toList()
    }

    companion object {
        const val DEFAULT_SUGGESTION_LIMIT = 5

        private val COMBINING_MARKS_REGEX = Regex("\\p{M}+")
        private val MULTI_SPACE_REGEX = Regex("\\s+")
        private val NON_ALNUM_SPACE_REGEX = Regex("[^a-z0-9\\s]")

        // Số lượng ở đầu kèm (hoặc không kèm) đơn vị đo / phân loại (đồng bộ với IngredientParser ở P1)
        private val LEADING_QTY_WITH_UNIT_REGEX = Regex(
            "^\\d+(?:[.,]\\d+)?\\s*(?:" +
                "kg|kilogram|kilogam|gram|gam|gr|g|ml|mililit|mililít|lít|lit|l|" +
                "quả|qua|trái|trai|củ|cu|bó|bo|mớ|mo|hộp|hop|gói|goi|chai|lon|túi|tui|bịch|bich|hũ|hu|" +
                "con|miếng|mieng|lát|lat|khoanh|khúc|khuc|nhánh|nhanh|tép|tep|cây|cay|cái|cai|ổ|o|" +
                "chén|chen|bát|bat|thìa|thia|muỗng|muong|lạng|lang|cân|can|ký|ky|kí|ki|loại|loai" +
                ")?(?:\\s+|$)"
        )

        // Từ đơn vị / loại nguyên liệu đứng đầu (chỉ xóa khi còn phần tên phía sau; giữ an toàn cho "bò"/"bơ"/"cải"/"cần"/"hủ"/"gỏi")
        private val LEADING_UNIT_WORD_REGEX = Regex(
            "^(?:" +
                "quả|qua|trái|trai|củ|cu|bó|mớ|hộp|hop|gói|chai|lon|túi|tui|bịch|bich|hũ|" +
                "con|miếng|mieng|lát|lat|khoanh|khúc|khuc|nhánh|nhanh|tép|tep|cây|cái|ổ|" +
                "chén|chen|bát|bat|thìa|thia|muỗng|muong|lạng|lang|cân|ký|kí|" +
                "kg|kilogram|kilogam|gram|gam|gr|ml|mililit|mililít|lít|lit|loại|loai" +
                ")\\s+"
        )

        fun stripDiacritics(input: String): String {
            val replacedD = input
                .replace('đ', 'd')
                .replace('Đ', 'D')
            val decomposed = Normalizer.normalize(replacedD, Normalizer.Form.NFD)
            return COMBINING_MARKS_REGEX.replace(decomposed, "")
        }

        fun stripForPrefix(query: String): String {
            val noAccent = stripDiacritics(query).lowercase(Locale.ROOT)
            return NON_ALNUM_SPACE_REGEX
                .replace(noAccent, " ")
                .replace(MULTI_SPACE_REGEX, " ")
                .trim()
        }

        fun normalize(name: String): String {
            var current = name
                .trim()
                .lowercase(Locale.ROOT)
                .replace(MULTI_SPACE_REGEX, " ")
            if (current.isEmpty()) return ""

            // Bước 1: bỏ cụm số lượng (+ đơn vị đi kèm nếu có) ở đầu chuỗi
            val afterQty = LEADING_QTY_WITH_UNIT_REGEX.replace(current, "").trim()
            if (afterQty.isNotEmpty()) {
                current = afterQty
            }

            // Bước 2: bỏ từ đơn vị / loại đứng đầu trước khi bỏ dấu (tránh nhầm "bó" với "bò"/"bơ")
            while (true) {
                val stripped = LEADING_UNIT_WORD_REGEX.replace(current, "").trim()
                if (stripped.isEmpty() || stripped == current) break
                current = stripped
            }

            // Bước 3: bỏ dấu tiếng Việt (bao gồm đ -> d), gom khoảng trắng thừa
            val noAccent = stripDiacritics(current).lowercase(Locale.ROOT)
            return NON_ALNUM_SPACE_REGEX
                .replace(noAccent, " ")
                .replace(MULTI_SPACE_REGEX, " ")
                .trim()
        }

        private fun normalizeEnglish(en: String): String =
            en.trim().lowercase(Locale.ROOT).replace(MULTI_SPACE_REGEX, " ")
    }
}
