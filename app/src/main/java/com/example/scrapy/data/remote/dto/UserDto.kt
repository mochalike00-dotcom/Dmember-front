package com.example.scrapy.data.remote.dto

data class UpdateReminderSettingRequestDto(
    val remindDaysBefore: Int
)

data class UserResponseDto(
    val id: Long,
    val nickname: String,
    val linked: Boolean,
    val instagramUsername: String?,
    val remindDaysBefore: Int?
) {
}