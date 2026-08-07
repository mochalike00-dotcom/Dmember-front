package com.example.scrapy.data.remote.dto

data class PageResponseDto<T>(
    val content: List<T>,
    val totalElements: Long,
    val totalPages: Int,
    val number: Int,
    val size: Int
)