package com.example.scrapy.data.remote.dto

data class ItemResponseDto(
    val id: Long,
    val category: String,
    val title: String,
    val content: String?,
    val sourceUrl: String?,
    val dueDate: String?,
    val isDone: Boolean,
    val tags: List<String>,
    val savedAt: String?,
    val createdAt: String
)
