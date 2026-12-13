package com.ute.cuuhotulanh.util

import com.ute.cuuhotulanh.data.local.IngredientEntity
import com.ute.cuuhotulanh.model.Recipe
import java.util.Calendar
import java.util.concurrent.TimeUnit

typealias RecipeFilter = (Recipe) -> Boolean

/**
 * Kiểu sắp xếp danh sách công thức sau khi lọc (BR-33).
 */
enum class RecipeSort {
    NONE,
    FEWEST_MISSING,
    FASTEST
}

/**
 * Thời gian nấu hợp lệ (phút); trả về null nếu không rõ thời gian (time <= 0).
 */
val Recipe.readyInMinutes: Int?
    get() = time.takeIf { it > 0 }

/**
 * Bộ lọc và sắp xếp công thức món ăn dạng hàm bậc cao / lambda (F06, BR-07, BR-33).
 */
object RecipeFilters {

    const val QUICK_MAX_MINUTES = 15
    const val EXPIRING_THRESHOLD_DAYS = 3L

    /**
     * Lọc món nấu nhanh: có thời gian nấu xác định (readyInMinutes != null) và <= 15 phút (BR-07).
     */
    val quick: RecipeFilter = { recipe ->
        val minutes = recipe.readyInMinutes
        minutes != null && minutes <= QUICK_MAX_MINUTES
    }

    /**
     * Lọc món đã đủ tất cả nguyên liệu (không thiếu nguyên liệu nào).
     */
    val enoughIngredients: RecipeFilter = { recipe ->
        recipe.ingredientMiss == 0
    }

    /**
     * Lọc món thiếu tối đa [max] nguyên liệu.
     */
    fun maxMissing(max: Int): RecipeFilter = { recipe ->
        recipe.ingredientMiss <= max
    }

    /**
     * Hàm bậc cao trả về bộ lọc (Recipe) -> Boolean kiểm tra món có sử dụng
     * ít nhất một nguyên liệu nằm trong danh sách sắp hết hạn [expiringNames].
     *
     * Hỗ trợ khớp tên tiếng Anh, tiếng Việt (có/không dấu), số nhiều tiếng Anh
     * và khớp cụm từ theo ranh giới từ (tránh nhầm "egg" với "eggplant").
     */
    fun usesExpiring(
        expiringNames: Collection<String>,
        translator: IngredientTranslator? = null
    ): RecipeFilter {
        val normalizedTargets = buildSet {
            for (raw in expiringNames) {
                val base = normalizeForMatch(raw)
                if (base.isNotEmpty()) add(base)
                val translated = translator?.translate(raw)?.let(::normalizeForMatch)
                if (!translated.isNullOrEmpty()) add(translated)
            }
        }

        if (normalizedTargets.isEmpty()) {
            return { false }
        }

        return { recipe ->
            val recipeIngredients = (recipe.usedNames + recipe.missedNames)
                .map(::normalizeForMatch)
                .filter { it.isNotEmpty() }

            recipeIngredients.any { ingredientName ->
                normalizedTargets.any { expiring ->
                    matchesIngredientName(ingredientName, expiring)
                }
            }
        }
    }

    /**
     * Áp dụng đồng thời tất cả bộ lọc (logic AND qua filters.all) và tùy chọn
     * sắp xếp món thiếu ít nguyên liệu nhất lên đầu (BR-07, BR-33).
     */
    fun apply(
        recipes: List<Recipe>,
        filters: List<RecipeFilter> = emptyList(),
        sortByFewestMissing: Boolean = false
    ): List<Recipe> = apply(
        recipes = recipes,
        filters = filters,
        sort = if (sortByFewestMissing) RecipeSort.FEWEST_MISSING else RecipeSort.NONE
    )

    /**
     * Áp dụng danh sách bộ lọc bằng `filter { r -> filters.all { it(r) } }`
     * và sắp xếp kết quả bằng `sortedBy` theo [sort] (BR-07, BR-33).
     */
    fun apply(
        recipes: List<Recipe>,
        filters: List<RecipeFilter>,
        sort: RecipeSort
    ): List<Recipe> {
        val filtered = recipes.filter { r -> filters.all { it(r) } }
        return when (sort) {
            RecipeSort.NONE -> filtered
            RecipeSort.FEWEST_MISSING -> filtered.sortedBy { it.ingredientMiss }
            RecipeSort.FASTEST -> filtered.sortedBy { it.readyInMinutes ?: Int.MAX_VALUE }
        }
    }

    /**
     * Trích xuất tên (tiếng Anh & tiếng Việt) của các nguyên liệu sắp hết hạn
     * trong tủ lạnh theo ngưỡng BR-08 (còn <= 3 ngày hoặc đã quá hạn).
     */
    fun extractExpiringNames(
        ingredients: List<IngredientEntity>,
        today: SimpleDate = SimpleDate.today(),
        thresholdDays: Long = EXPIRING_THRESHOLD_DAYS
    ): Set<String> = buildSet {
        for (item in ingredients) {
            if (isExpiringSoon(item.expiryDate, today, thresholdDays)) {
                item.apiName.trim().takeIf { it.isNotEmpty() }?.let { add(it) }
                item.NameVi.trim().takeIf { it.isNotEmpty() }?.let { add(it) }
            }
        }
    }

    /**
     * Kiểm tra một chuỗi ngày hết hạn (dd/MM/yyyy hoặc d/M/yyyy) có thuộc nhóm
     * "nên dùng sớm" (còn <= [thresholdDays] ngày hoặc đã hết hạn) hay không (BR-08).
     */
    fun isExpiringSoon(
        expiryDate: String?,
        today: SimpleDate = SimpleDate.today(),
        thresholdDays: Long = EXPIRING_THRESHOLD_DAYS
    ): Boolean {
        if (expiryDate.isNullOrBlank()) return false
        val parsed = Validators.parseFlexibleDate(expiryDate) ?: return false
        val diffDays = daysBetween(today, parsed)
        return diffDays <= thresholdDays
    }

    private fun daysBetween(from: SimpleDate, to: SimpleDate): Long {
        val fromCal = Calendar.getInstance().apply {
            set(from.year, from.month - 1, from.day, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val toCal = Calendar.getInstance().apply {
            set(to.year, to.month - 1, to.day, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return TimeUnit.MILLISECONDS.toDays(toCal.timeInMillis - fromCal.timeInMillis)
    }

    private fun normalizeForMatch(name: String): String {
        val normalized = IngredientTranslator.normalize(name)
        if (normalized.isEmpty()) return ""
        return normalized
            .split(" ")
            .filter { it.isNotEmpty() }
            .joinToString(" ", transform = ::singularizeWord)
    }

    private fun singularizeWord(word: String): String = when {
        word.length > 4 && word.endsWith("ies") -> word.dropLast(3) + "y"
        word.length > 3 && (
            word.endsWith("oes") ||
                word.endsWith("ches") ||
                word.endsWith("shes") ||
                word.endsWith("xes") ||
                word.endsWith("sses")
            ) -> word.dropLast(2)
        word.length > 3 && word.endsWith("s") && !word.endsWith("ss") -> word.dropLast(1)
        else -> word
    }

    private fun matchesIngredientName(ingredient: String, target: String): Boolean {
        if (ingredient == target) return true
        val paddedIngredient = " $ingredient "
        val paddedTarget = " $target "
        return paddedIngredient.contains(paddedTarget) || paddedTarget.contains(paddedIngredient)
    }
}
