package com.example.scrapy.data.repository

import com.example.scrapy.data.remote.api.NotificationApi
import com.example.scrapy.data.remote.dto.NotificationResponseDto
import com.example.scrapy.data.remote.dto.ReminderType

class NotificationRepository(
    private val notificationApi: NotificationApi
) {
    private val useMockData = false

    suspend fun getNotifications(): List<NotificationResponseDto> {
        return if (useMockData) {
            getMockNotifications()
        } else {
            val response = notificationApi.getNotifications()

            if (!response.success) {
                error(response.message)
            }

            response.data ?: emptyList()
        }
    }

    suspend fun markAsRead(notificationId: Long) {
        if (useMockData) {
            // mock 테스트 중에는 서버 API를 호출하지 않음
            return
        }

        val response = notificationApi.markAsRead(notificationId)

        if (!response.success) {
            error(response.message)
        }
    }

    private fun getMockNotifications(): List<NotificationResponseDto> {
        return listOf(
            NotificationResponseDto(
                id = 101L,
                type = ReminderType.DEADLINE,
                title = "자료구조 과제 제출 알림",
                itemId = 1L,
                isRead = false,
                sentAt = "2026-07-31T09:00:00"
            ),
            NotificationResponseDto(
                id = 102L,
                type = ReminderType.DEADLINE,
                title = "팀 프로젝트 회의 알림",
                itemId = 2L,
                isRead = false,
                sentAt = "2026-07-31T10:00:00"
            ),
            NotificationResponseDto(
                id = 103L,
                type = ReminderType.REMIND,
                title = "클린 아키텍처 책을 다시 확인해보세요",
                itemId = 4L,
                isRead = false,
                sentAt = "2026-07-31T11:00:00"
            ),
            NotificationResponseDto(
                id = 104L,
                type = ReminderType.REMIND,
                title = "Life Calendar 앱 아이디어를 다시 확인해보세요",
                itemId = 5L,
                isRead = false,
                sentAt = "2026-07-31T12:00:00"
            )
        )
    }
}