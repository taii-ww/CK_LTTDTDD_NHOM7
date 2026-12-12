package com.ute.cuuhotulanh.data.remote

import com.ute.cuuhotulanh.BuildConfig
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/** Tạo Retrofit duy nhất cho toàn app. Key đọc từ BuildConfig.SPOONACULAR_KEY (local.properties). */
object RetrofitClient {

    private const val BASE_URL = "https://api.spoonacular.com/"

    // Interceptor tự gắn API key vào mọi request, nơi khác không cần biết key
    private val apiKeyInterceptor = Interceptor { chain ->
        val request = chain.request().newBuilder()
            .header("x-api-key", BuildConfig.SPOONACULAR_KEY)
            .build()
        chain.proceed(request)
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        // Debug: in cả body để kiểm tra JSON; release: tắt hẳn
        level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BODY
        else HttpLoggingInterceptor.Level.NONE
        redactHeader("x-api-key") // không in key ra Logcat
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(apiKeyInterceptor)
        .addInterceptor(loggingInterceptor)
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    val api: SpoonacularApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SpoonacularApi::class.java)
    }
}
