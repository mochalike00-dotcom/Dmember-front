package com.example.scrapy.data.remote.api

import com.example.scrapy.data.remote.dto.ApiResponseDto
import com.example.scrapy.data.remote.dto.LinkCodeResponseDto
import com.example.scrapy.data.remote.dto.LinkStatusResponseDto
import retrofit2.Response
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST

interface LinkApi {

    @POST("api/link/code")
    suspend fun issueCode(): Response<ApiResponseDto<LinkCodeResponseDto>>

    @GET("api/link/status")
    suspend fun getStatus(): Response<ApiResponseDto<LinkStatusResponseDto>>

    @DELETE("api/link")
    suspend fun unlink(): Response<ApiResponseDto<Unit>>
}