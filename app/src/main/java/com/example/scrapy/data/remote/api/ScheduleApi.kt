package com.example.scrapy.data.remote.api

import com.example.scrapy.data.remote.dto.ApiResponseDto
import com.example.scrapy.data.remote.dto.ScheduleCreateRequestDto
import com.example.scrapy.data.remote.dto.ScheduleResponseDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ScheduleApi {

    @GET("api/schedules")
    suspend fun getSchedules(
        @Query("year") year: Int,
        @Query("month") month: Int
    ): ApiResponseDto<List<ScheduleResponseDto>>

    @GET("api/schedules/{id}")
    suspend fun getScheduleDetail(
        @Path("id") id: Long
    ): ApiResponseDto<ScheduleResponseDto>

    @POST("api/schedules")
    suspend fun createSchedule(
        @Body request: ScheduleCreateRequestDto
    ): ApiResponseDto<ScheduleResponseDto>
}