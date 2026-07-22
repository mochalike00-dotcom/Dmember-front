package com.example.scrapy.model

data class NotificationSetting(
    val schedulePushEnabled: Boolean,
    val scheduleMode: String, // "AI" or "MANUAL"
    val scheduleDaysBefore: Int,
    val archivePushEnabled: Boolean,
    val archiveDaysAfter: Int
)
