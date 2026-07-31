package com.example.scrapy.data.remote.dto

data class ApiResponseDto<T>(
    val success: Boolean,
    val code: String,
    val data: T?,
    val message: String
)