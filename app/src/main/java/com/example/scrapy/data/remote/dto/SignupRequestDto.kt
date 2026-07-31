package com.example.scrapy.data.remote.dto

data class SignupRequestDto(
    val loginId: String,
    val password: String,
    val nickname: String
)