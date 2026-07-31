package com.example.scrapy.data.remote.dto

data class HomeResponseDto(
    val upcoming: List<UpcomingDto>,
    val recent: List<RecentDto>
)

data class UpcomingDto(
    val id: Long,
    val title: String,
    val dueDate: String?,
    val dDay: Long
)

data class RecentDto(
    val id: Long,
    val category: String,
    val title: String
)
