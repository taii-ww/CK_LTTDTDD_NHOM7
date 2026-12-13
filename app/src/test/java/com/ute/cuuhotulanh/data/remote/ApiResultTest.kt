package com.ute.cuuhotulanh.data.remote

import com.google.gson.JsonSyntaxException
import com.ute.cuuhotulanh.util.asRecipeError
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

class ApiResultTest {
    private fun http(code: Int) = HttpException(Response.error<Any>(code, "error".toResponseBody()))

    private fun checkError(exception: Exception, type: Class<out RecipeError>, message: String) = runBlocking {
        val error = safeApiCall<Unit> { throw exception }.exceptionOrNull()!!
        assertTrue(type.isInstance(error))
        assertEquals(message, error.message)
        assertSame(exception, error.cause)
    }

    @Test fun network() = checkError(IOException("technical"), RecipeError.Network::class.java,
        "Không có kết nối mạng. Vui lòng kiểm tra và thử lại.")
    @Test fun unauthorized() = checkError(http(401), RecipeError.InvalidKey::class.java,
        "Khóa API không hợp lệ hoặc chưa kích hoạt")
    @Test fun forbidden() = checkError(http(403), RecipeError.InvalidKey::class.java,
        "Khóa API không hợp lệ hoặc chưa kích hoạt")
    @Test fun quota() = checkError(http(402), RecipeError.Quota::class.java,
        "Đã hết lượt tra cứu món ăn hôm nay. Vui lòng thử lại sau.")
    @Test fun rateLimited() = checkError(http(429), RecipeError.RateLimited::class.java,
        "Gọi quá nhanh, vui lòng thử lại sau vài giây")
    @Test fun serverError() = checkError(http(500), RecipeError.Other::class.java,
        "Máy chủ đang gặp sự cố, vui lòng thử lại sau")
    @Test fun otherHttpError() = checkError(http(404), RecipeError.Other::class.java,
        "Đã xảy ra lỗi. Vui lòng thử lại.")
    @Test fun invalidJson() = checkError(JsonSyntaxException("technical"), RecipeError.Other::class.java,
        "Dữ liệu trả về không hợp lệ")
    @Test fun unexpectedError() = checkError(IllegalStateException("technical"), RecipeError.Other::class.java,
        "Đã xảy ra lỗi. Vui lòng thử lại.")
    @Test fun conversionHidesTechnicalMessage() {
        val cause = IllegalStateException("technical")
        val error = cause.asRecipeError()
        assertEquals("Đã xảy ra lỗi. Vui lòng thử lại.", error.message)
        assertSame(cause, error.cause)
    }
    @Test fun cancellationIsRethrown() = runBlocking {
        val cancellation = CancellationException("cancelled")
        try {
            safeApiCall<Unit> { throw cancellation }
            throw AssertionError("Cancellation was swallowed")
        } catch (caught: CancellationException) {
            assertSame(cancellation, caught)
        }
    }
}
