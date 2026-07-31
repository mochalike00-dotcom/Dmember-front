package com.example.scrapy.data.remote.dto

data class ScheduleCreateRequestDto(
    val title: String,
    val dueDate: String,
    val memo: String?,
    val alarmEnabled: Boolean,
    val alarmDaysBefore: Int?
)