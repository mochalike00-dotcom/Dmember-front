package com.example.scrapy.data.remote.api

import com.example.scrapy.data.remote.dto.ApiResponseDto
import com.example.scrapy.data.remote.dto.LoginRequestDto
import com.example.scrapy.data.remote.dto.LoginResponseDto
import com.example.scrapy.data.remote.dto.SignupRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("api/auth/signup")
    suspend fun signup(
        @Body request: SignupRequestDto
    ): Response<ApiResponseDto<Map<String, Long>>>

    @POST("api/auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): Response<ApiResponseDto<LoginResponseDto>>
}