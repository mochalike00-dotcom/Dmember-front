package com.example.scrapy.data.remote.dto

data class ItemUpdateRequestDto(
    val category: String? = null,
    val title: String? = null,
    val content: String? = null,
    val dueDate: String? = null,
    val isDone: Boolean? = null
)