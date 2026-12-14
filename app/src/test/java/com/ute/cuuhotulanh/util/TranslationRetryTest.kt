package com.ute.cuuhotulanh.util

import java.io.IOException
import kotlinx.coroutines.CancellationException
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response

class TranslationRetryTest {
    private fun http(code: Int) = HttpException(Response.error<Any>(code, "error".toResponseBody()))

    @Test fun ioExceptionRetries() = assertTrue(shouldRetryTranslation(IOException(), false))
    @Test fun server503Retries() = assertTrue(shouldRetryTranslation(http(503), false))
    @Test fun rateLimitRetries() = assertTrue(shouldRetryTranslation(http(429), false))
    @Test fun badRequestDoesNotRetry() = assertFalse(shouldRetryTranslation(http(400), false))
    @Test fun unauthorizedDoesNotRetry() = assertFalse(shouldRetryTranslation(http(401), false))
    @Test fun invalidJsonRetries() = assertTrue(shouldRetryTranslation(null, true))
    @Test fun cancellationNeverRetries() {
        assertFalse(shouldRetryTranslation(CancellationException(), false))
        assertFalse(shouldRetryTranslation(CancellationException(), true))
    }
}
