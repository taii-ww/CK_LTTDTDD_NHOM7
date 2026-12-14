package com.ute.cuuhotulanh.data.repository

import android.util.Log
import com.google.gson.Gson
import com.google.gson.JsonParser
import com.ute.cuuhotulanh.BuildConfig
import com.ute.cuuhotulanh.data.remote.gemini.GeminiClient
import com.ute.cuuhotulanh.data.remote.gemini.GeminiConfig
import com.ute.cuuhotulanh.data.remote.gemini.GeminiContent
import com.ute.cuuhotulanh.data.remote.gemini.GeminiPart
import com.ute.cuuhotulanh.data.remote.gemini.GeminiRequest
import com.ute.cuuhotulanh.data.remote.safeApiCall
import com.ute.cuuhotulanh.util.TranslatedRecipe
import com.ute.cuuhotulanh.util.parseTranslation
import com.ute.cuuhotulanh.util.shouldRetryTranslation
import kotlinx.coroutines.delay
import retrofit2.HttpException

class RecipeTranslationRepository {
    companion object {
        private const val PROMPT = "Bạn là biên dịch viên nấu ăn. Dịch nội dung công thức từ tiếng Anh sang tiếng Việt tự nhiên, ngắn gọn. Đổi đơn vị gọi tên cho quen thuộc (tablespoon→muỗng canh, teaspoon→muỗng cà phê, cup→cốc, clove→tép), giữ nguyên con số. Trả về CHỈ JSON cùng cấu trúc và cùng số phần tử với đầu vào."
        private val cache = mutableMapOf<Int, TranslatedRecipe>()
    }

    fun cached(recipeId: Int): TranslatedRecipe? = synchronized(cache) { cache[recipeId] }

    suspend fun translate(
        recipeId: Int,
        name: String,
        description: String,
        ingredients: List<String>,
        steps: List<String>,
        force: Boolean = false
    ): Result<TranslatedRecipe> {
        if (!force) cached(recipeId)?.let { return Result.success(it) }
        val input = Gson().toJson(mapOf("name" to name, "description" to description,
            "ingredients" to ingredients, "steps" to steps))
        val request = GeminiRequest(listOf(GeminiContent(listOf(GeminiPart(text = "$PROMPT\n$input")))))
        repeat(2) { attempt ->
            val result = safeApiCall {
                val response = GeminiClient.api.generate(GeminiConfig.MODEL, request)
                val text = response.candidates?.firstOrNull()?.content?.parts
                    ?.mapNotNull { it.text }?.joinToString("").orEmpty()
                val parsed = parseTranslation(text, name, description, ingredients, steps)
                if (BuildConfig.DEBUG) logParseDiagnostics(text, ingredients.size, steps.size, parsed == null)
                parsed ?: throw TranslationParseException()
            }
            result.getOrNull()?.let {
                synchronized(cache) { cache[recipeId] = it }
                return Result.success(it)
            }
            val error = result.exceptionOrNull()!!
            val cause = error.cause ?: error
            if (BuildConfig.DEBUG) {
                val http = cause as? HttpException
                val body = runCatching { http?.response()?.errorBody()?.string().orEmpty() }.getOrDefault("")
                val safeBody = if (BuildConfig.GEMINI_KEY.isNotEmpty()) body.replace(BuildConfig.GEMINI_KEY, "[redacted]") else body
                Log.d("TranslateGemini", "Translation failed: ${cause.javaClass.simpleName}" +
                    if (http != null) " HTTP ${http.code()} ${safeBody.take(200)}" else "")
            }
            if (attempt == 1 || !shouldRetryTranslation(cause, cause is TranslationParseException)) return result
            delay(2000)
        }
        error("Unreachable")
    }

    private fun logParseDiagnostics(text: String, ingredientCount: Int, stepCount: Int, failed: Boolean) {
        val clean = text.trim().removePrefix("```json").removePrefix("```").removeSuffix("```").trim()
        val mismatch = try {
            val root = JsonParser.parseString(clean).asJsonObject
            listOf("ingredients" to ingredientCount, "steps" to stepCount).any { (key, count) ->
                val value = root.get(key)
                value != null && value.isJsonArray && value.asJsonArray.size() != count
            }
        } catch (e: Exception) { false }
        if (failed || mismatch) {
            val safeText = if (BuildConfig.GEMINI_KEY.isNotEmpty()) text.replace(BuildConfig.GEMINI_KEY, "[redacted]") else text
            Log.d("TranslateGemini", "${if (failed) "JSON hỏng" else "Số phần tử lệch"}: đầu=${safeText.take(200)} cuối=${safeText.takeLast(100)}")
        }
    }

    private class TranslationParseException : Exception()
}
