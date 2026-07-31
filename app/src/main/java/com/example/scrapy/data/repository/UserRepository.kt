package com.example.scrapy.data.repository

import com.example.scrapy.data.remote.RetrofitClient
import com.example.scrapy.data.remote.api.UserApi
import com.example.scrapy.data.remote.dto.DeviceTokenRequestDto
import com.example.scrapy.data.remote.dto.UpdateReminderSettingRequestDto
import com.example.scrapy.data.remote.dto.UserResponseDto

class UserRepository(
    private val userApi: UserApi = RetrofitClient.userApi
) {

    suspend fun getMe(): Result<UserResponseDto> {
        return runCatching {
            val response = userApi.getMe()

            if (!response.success || response.data == null) {
                throw IllegalStateException(response.message)
            }

            response.data
        }
    }

    suspend fun updateReminderSetting(
        remindDaysBefore: Int
    ): Result<UserResponseDto> {
        return runCatching {
            val response = userApi.updateReminderSetting(
                UpdateReminderSettingRequestDto(
                    remindDaysBefore = remindDaysBefore
                )
            )

            if (!response.success || response.data == null) {
                throw IllegalStateException(response.message)
            }

            response.data
        }
    }

    suspend fun registerDeviceToken(
        token: String
    ) = userApi.registerDeviceToken(
        DeviceTokenRequestDto(
            fcmToken = token
        )
    )
}