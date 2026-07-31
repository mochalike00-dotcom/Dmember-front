package com.example.scrapy.data.remote.api

import com.example.scrapy.data.remote.dto.NotificationResponseDto
import com.example.scrapy.data.remote.dto.ApiResponseDto
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path

interface NotificationApi {

    @GET("api/notifications")
    suspend fun getNotifications():
            ApiResponseDto<List<NotificationResponseDto>>

    @PATCH("api/notifications/{id}/read")
    suspend fun markAsRead(
        @Path("id") id: Long
    ): ApiResponseDto<Unit>
}