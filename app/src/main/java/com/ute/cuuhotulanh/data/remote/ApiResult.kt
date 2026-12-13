package com.ute.cuuhotulanh.data.remote

import com.google.gson.JsonParseException
import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Phân loại lỗi mạng, quota, giới hạn tốc độ, khóa API và lỗi khác.
 * Kế thừa Exception để nằm được trong Result.failure(...).
 * TODO: chuyển chuỗi tiếng Việt sang strings.xml khi dọn code.
 */
sealed class RecipeError(message: String, cause: Throwable? = null) : Exception(message, cause) {
    class Network(cause: Throwable? = null) :
        RecipeError("Không có kết nối mạng. Vui lòng kiểm tra và thử lại.", cause)

    class Quota(val httpCode: Int, cause: Throwable? = null) :
        RecipeError("Đã hết lượt tra cứu món ăn hôm nay. Vui lòng thử lại sau.", cause)

    class RateLimited(cause: Throwable? = null) :
        RecipeError("Gọi quá nhanh, vui lòng thử lại sau vài giây", cause)

    class InvalidKey(cause: Throwable? = null) :
        RecipeError("Khóa API không hợp lệ hoặc chưa kích hoạt", cause)

    class Other(detail: String?, cause: Throwable? = null) :
        RecipeError(detail ?: "Đã xảy ra lỗi. Vui lòng thử lại.", cause)
}

/** Chạy 1 lệnh gọi API và đổi mọi ngoại lệ thành Result.failure(RecipeError). */
suspend fun <T> safeApiCall(block: suspend () -> T): Result<T> =
    try {
        Result.success(block())
    } catch (e: CancellationException) {
        throw e // không nuốt việc hủy coroutine
    } catch (e: IOException) {
        Result.failure(RecipeError.Network(e))
    } catch (e: HttpException) {
        when (e.code()) {
            401, 403 -> Result.failure(RecipeError.InvalidKey(e))
            402 -> Result.failure(RecipeError.Quota(e.code(), e))
            429 -> Result.failure(RecipeError.RateLimited(e))
            in 500..599 -> Result.failure(RecipeError.Other("Máy chủ đang gặp sự cố, vui lòng thử lại sau", e))
            else -> Result.failure(RecipeError.Other(null, e))
        }
    } catch (e: JsonParseException) {
        Result.failure(RecipeError.Other("Dữ liệu trả về không hợp lệ", e))
    } catch (e: Exception) {
        Result.failure(RecipeError.Other(null, e))
    }
