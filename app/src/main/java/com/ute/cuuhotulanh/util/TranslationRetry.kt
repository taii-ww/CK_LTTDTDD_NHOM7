package com.ute.cuuhotulanh.util

import java.io.IOException
import kotlinx.coroutines.CancellationException
import retrofit2.HttpException

fun shouldRetryTranslation(error: Throwable?, parseFailed: Boolean): Boolean {
    if (error is CancellationException) return false
    if (parseFailed) return true
    return error is IOException || (error is HttpException && error.code() in setOf(429, 500, 502, 503, 504))
}
