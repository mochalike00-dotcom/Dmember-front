package com.example.scrapy.data.remote.api

import com.example.scrapy.data.remote.dto.ApiResponseDto
import com.example.scrapy.data.remote.dto.DeviceTokenRequestDto
import com.example.scrapy.data.remote.dto.UpdateReminderSettingRequestDto
import com.example.scrapy.data.remote.dto.UserResponseDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST

interface UserApi {

    @GET("/api/users/me")
    suspend fun getMe(): ApiResponseDto<UserResponseDto>

    @PATCH("/api/users/me")
    suspend fun updateReminderSetting(
        @Body request: UpdateReminderSettingRequestDto
    ): ApiResponseDto<UserResponseDto>

    @POST("api/users/me/device-token")
    suspend fun registerDeviceToken(
        @Body request: DeviceTokenRequestDto
    ): Response<ApiResponseDto<Unit>>
}