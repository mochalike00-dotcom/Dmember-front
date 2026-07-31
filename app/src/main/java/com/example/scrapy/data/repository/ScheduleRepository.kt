package com.example.scrapy.data.repository

import com.example.scrapy.data.remote.api.ScheduleApi
import com.example.scrapy.data.remote.dto.ScheduleCreateRequestDto
import com.example.scrapy.data.remote.dto.ScheduleResponseDto

class ScheduleRepository(
    private val scheduleApi: ScheduleApi
) {
    suspend fun getSchedules(
        year: Int,
        month: Int
    ): List<ScheduleResponseDto> {
        val response = scheduleApi.getSchedules(
            year = year,
            month = month
        )

        if (!response.success) {
            error(response.message)
        }

        return response.data ?: emptyList()
    }

    suspend fun createSchedule(
        request: ScheduleCreateRequestDto
    ): ScheduleResponseDto {
        val response = scheduleApi.createSchedule(request)

        if (!response.success) {
            error(response.message)
        }

        return response.data
            ?: error("등록된 일정 정보가 없습니다.")
    }
}