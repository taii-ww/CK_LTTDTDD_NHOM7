package com.ute.cuuhotulanh.data.repository

import android.util.Log
import com.google.gson.Gson
import com.ute.cuuhotulanh.BuildConfig
import com.ute.cuuhotulanh.data.remote.gemini.GeminiClient
import com.ute.cuuhotulanh.data.remote.gemini.GeminiConfig
import com.ute.cuuhotulanh.data.remote.gemini.GeminiContent
import com.ute.cuuhotulanh.data.remote.gemini.GeminiPart
import com.ute.cuuhotulanh.data.remote.gemini.GeminiRequest
import com.ute.cuuhotulanh.data.remote.safeApiCall
import com.ute.cuuhotulanh.util.TranslatedRecipe
import com.ute.cuuhotulanh.util.parseTranslation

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
        steps: List<String>
    ): Result<TranslatedRecipe> {
        cached(recipeId)?.let { return Result.success(it) }
        val input = Gson().toJson(mapOf("name" to name, "description" to description,
            "ingredients" to ingredients, "steps" to steps))
        val result = safeApiCall {
            val request = GeminiRequest(listOf(GeminiContent(listOf(GeminiPart(text = "$PROMPT\n$input")))))
            val response = GeminiClient.api.generate(GeminiConfig.MODEL, request)
            val text = response.candidates?.firstOrNull()?.content?.parts
                ?.mapNotNull { it.text }?.joinToString("").orEmpty()
            if (BuildConfig.DEBUG) Log.d("TranslateGemini", text)
            parseTranslation(text, name, description, ingredients, steps)
                ?: throw IllegalArgumentException("Invalid translation JSON")
        }
        result.onSuccess { synchronized(cache) { cache[recipeId] = it } }
            .onFailure { if (BuildConfig.DEBUG) Log.d("TranslateGemini", "Translation failed: ${it.javaClass.simpleName}") }
        return result
    }
}
