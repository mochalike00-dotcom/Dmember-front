package com.example.scrapy.data.remote.dto

data class ItemCreateRequestDto(
    val category: String,
    val title: String,
    val content: String?,
    val sourceUrl: String?,
    val dueDate: String?,
    val tags: List<String>
)
