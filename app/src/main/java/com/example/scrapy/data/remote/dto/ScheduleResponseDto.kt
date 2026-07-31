package com.example.scrapy.data.remote.dto

data class ScheduleResponseDto(
    val id: Long,
    val title: String,
    val dueDate: String,
    val remindAt: String?,
    val isDone: Boolean,
    val sourceUrl: String?,
    val tags: List<String>
)