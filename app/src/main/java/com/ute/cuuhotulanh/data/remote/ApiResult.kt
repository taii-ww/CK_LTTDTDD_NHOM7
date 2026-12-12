package com.ute.cuuhotulanh.data.remote

import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

/**
 * Phân loại lỗi khi gọi API (3 nhóm):
 *  - Network : mất mạng / timeout (IOException)
 *  - Quota   : HTTP 402 (hết điểm trong ngày) hoặc 429 (gọi quá nhanh)
 *  - Other   : mọi lỗi còn lại (401 sai key, 5xx, JSON lỗi...)
 * Kế thừa Exception để nằm được trong Result.failure(...).
 * TODO: chuyển chuỗi tiếng Việt sang strings.xml khi dọn code.
 */
sealed class RecipeError(message: String, cause: Throwable? = null) : Exception(message, cause) {
    class Network(cause: Throwable? = null) :
        RecipeError("Không có kết nối mạng. Vui lòng kiểm tra và thử lại.", cause)

    class Quota(val httpCode: Int, cause: Throwable? = null) :
        RecipeError("Đã hết lượt tra cứu món ăn hôm nay. Vui lòng thử lại sau.", cause)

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
            402, 429 -> Result.failure(RecipeError.Quota(e.code(), e))
            else -> Result.failure(RecipeError.Other("Lỗi máy chủ (${e.code()})", e))
        }
    } catch (e: Exception) {
        Result.failure(RecipeError.Other(e.message, e))
    }
