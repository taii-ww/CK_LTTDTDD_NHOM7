package com.ute.cuuhotulanh.data.remote.gemini

import com.google.gson.annotations.SerializedName
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Path

object GeminiConfig {
    const val MODEL = "gemini-3.8-flash"
    const val PROMPT = "Liệt kê các thực phẩm/nguyên liệu nấu ăn nhìn thấy trong ảnh (tối đa 8, bỏ qua vật không phải thực phẩm). Trả về CHỈ JSON: {\"items\":[{\"name_en\":\"tên tiếng Anh số ít chữ thường, vd egg, bell pepper\",\"name_vi\":\"tên tiếng Việt thông dụng\",\"expiry\":\"dd/MM/yyyy nếu đọc được hạn sử dụng trên bao bì, nếu không thì null\"}]}"
}

data class GeminiRequest(
    @SerializedName("contents") val contents: List<GeminiContent>,
    @SerializedName("generation_config") val generationConfig: GenerationConfig = GenerationConfig()
)
data class GeminiContent(@SerializedName("parts") val parts: List<GeminiPart>?)
data class GeminiPart(
    @SerializedName("inline_data") val inlineData: InlineData? = null,
    @SerializedName("text") val text: String? = null
)
data class InlineData(@SerializedName("mime_type") val mimeType: String, @SerializedName("data") val data: String)
data class GenerationConfig(@SerializedName("response_mime_type") val responseMimeType: String = "application/json")
data class GeminiResponse(@SerializedName("candidates") val candidates: List<GeminiCandidate>?)
data class GeminiCandidate(@SerializedName("content") val content: GeminiContent?)

interface GeminiApi {
    @POST("v1beta/models/{model}:generateContent")
    suspend fun generate(@Path("model") model: String, @Body body: GeminiRequest): GeminiResponse
}
