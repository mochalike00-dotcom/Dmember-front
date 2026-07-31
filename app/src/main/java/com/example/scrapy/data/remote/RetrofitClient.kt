package com.example.scrapy.data.remote

import com.example.scrapy.data.remote.api.AuthApi
import com.example.scrapy.data.remote.api.ItemApi
import com.example.scrapy.data.remote.api.LinkApi
import com.example.scrapy.data.remote.api.NotificationApi
import com.example.scrapy.data.remote.api.ScheduleApi
import com.example.scrapy.data.remote.api.UserApi
import com.example.scrapy.data.remote.local.TokenManager
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.getValue

object RetrofitClient {

    private const val BASE_URL = "https://dmember-back-production.up.railway.app/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val authInterceptor = Interceptor { chain ->
        val originalRequest = chain.request()
        val token = TokenManager.token

        val newRequest = originalRequest.newBuilder().apply {
            if (!token.isNullOrBlank()) {
                addHeader("Authorization", "Bearer $token")
            }
        }.build()

        chain.proceed(newRequest)
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()


    val itemApi: ItemApi = retrofit.create(ItemApi::class.java)
    val authApi: AuthApi = retrofit.create(AuthApi::class.java)
    val linkApi: LinkApi = retrofit.create(LinkApi::class.java)

    val notificationApi: NotificationApi =
        retrofit.create(NotificationApi::class.java)

    val scheduleApi: ScheduleApi =
        retrofit.create(ScheduleApi::class.java)

    val userApi: UserApi by lazy {
        retrofit.create(UserApi::class.java)
    }

}