package com.example.scrapy.data.repository

import com.example.scrapy.data.remote.RetrofitClient
import com.example.scrapy.data.remote.api.ItemApi
import com.example.scrapy.data.remote.dto.HomeResponseDto
import com.example.scrapy.data.remote.dto.ItemCreateRequestDto
import com.example.scrapy.data.remote.dto.ItemResponseDto
import com.example.scrapy.data.remote.dto.ItemUpdateRequestDto

class ItemRepository(
    private val itemApi: ItemApi
) {
    private val useMockData = false

    suspend fun getItems(): List<ItemResponseDto> {
        val response = itemApi.getItems()

        if (!response.success) {
            error(response.message)
        }

        return response.data?.content ?: emptyList()
    }

    private fun getMockItems(): List<ItemResponseDto> {
        return listOf(
            ItemResponseDto(
                id = 1L,
                category = "schedule",
                title = "자료구조 과제 제출",
                content = "트리 구현 과제 마무리하기",
                sourceUrl = null,
                dueDate = "2026-08-02",
                isDone = false,
                tags = listOf("학교", "과제"),
                savedAt = "2026-07-29T13:00:00",
                createdAt = "2026-07-29T13:00:00"
            ),
            ItemResponseDto(
                id = 2L,
                category = "schedule",
                title = "팀 프로젝트 회의",
                content = "백엔드 API 연결 확인",
                sourceUrl = null,
                dueDate = "2026-08-05",
                isDone = false,
                tags = listOf("프로젝트", "회의"),
                savedAt = "2026-07-28T15:30:00",
                createdAt = "2026-07-28T15:30:00"
            ),
            ItemResponseDto(
                id = 3L,
                category = "schedule",
                title = "코틀린 Coroutine 공부",
                content = "ViewModel과 StateFlow 정리",
                sourceUrl = "https://example.com/kotlin",
                dueDate = "2026-08-06",
                isDone = false,
                tags = listOf("Kotlin", "Android"),
                savedAt = "2026-07-27T18:00:00",
                createdAt = "2026-07-27T18:00:00"
            ),
            ItemResponseDto(
                id = 4L,
                category = "wishlist",
                title = "클린 아키텍처 책",
                content = "나중에 구매할 개발 서적",
                sourceUrl = null,
                dueDate = null,
                isDone = false,
                tags = listOf("책", "개발"),
                savedAt = "2026-07-26T12:00:00",
                createdAt = "2026-07-26T12:00:00"
            ),
            ItemResponseDto(
                id = 5L,
                category = "ideas",
                title = "Life Calendar 앱 아이디어",
                content = "잠금화면에 주 단위 점 표시",
                sourceUrl = null,
                dueDate = null,
                isDone = false,
                tags = listOf("사이드프로젝트", "아이디어"),
                savedAt = "2026-07-25T10:00:00",
                createdAt = "2026-07-25T10:00:00"
            )
        )
    }

    suspend fun updateItem(
        itemId: Long,
        request: ItemUpdateRequestDto
    ): ItemResponseDto {
        val response = itemApi.updateItem(itemId, request)

        if (!response.success) {
            error(response.message)
        }

        return response.data
            ?: error("수정된 게시물 정보가 없습니다.")
    }

    suspend fun deleteItem(itemId: Long) {
        val response = itemApi.deleteItem(itemId)

        if (!response.success) {
            error(response.message)
        }
    }
}


