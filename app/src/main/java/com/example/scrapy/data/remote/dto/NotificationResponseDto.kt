package com.example.scrapy.data.remote.dto

data class NotificationResponseDto(
    val id: Long,
    val type: ReminderType,
    val title: String,
    val itemId: Long,
    val isRead: Boolean,
    val sentAt: String
)

enum class ReminderType {
    DEADLINE,
    REMIND
}