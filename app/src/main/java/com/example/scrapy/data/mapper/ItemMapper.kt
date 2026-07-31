package com.example.scrapy.data.mapper

import com.example.scrapy.data.remote.dto.ItemResponseDto
import com.example.scrapy.model.ArchiveItem
import kotlin.text.lowercase

fun ItemResponseDto.toArchiveItem(): ArchiveItem {
    return ArchiveItem(
        id = id.toInt(),
        category = category.lowercase(),
        title = title,
        description = content.orEmpty(),
        url = sourceUrl.orEmpty(),
        date = dueDate?.substringBefore("T"),
        tags = tags,
        createdAt = createdAt.substringBefore("T"),
        imageUrls = emptyList()
    )
}
