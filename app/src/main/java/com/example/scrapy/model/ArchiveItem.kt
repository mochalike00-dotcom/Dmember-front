package com.example.scrapy.model

data class ArchiveItem(
    val id: Int,
    val category: String,
    val title: String,
    val description: String,
    val date: String? = null,
    val createdAt: String,
    val tags: List<String>,
    val url: String,
    val imageUrls: List<String> = emptyList()
)
