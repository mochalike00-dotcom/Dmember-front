package com.example.scrapy.data.remote.api

import com.example.scrapy.data.remote.dto.ApiResponseDto
import com.example.scrapy.data.remote.dto.HomeResponseDto
import com.example.scrapy.data.remote.dto.ItemCreateRequestDto
import com.example.scrapy.data.remote.dto.ItemResponseDto
import com.example.scrapy.data.remote.dto.ItemUpdateRequestDto
import com.example.scrapy.data.remote.dto.PageResponseDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path

interface ItemApi {

    @POST("api/items")
    suspend fun createItem(
        @Body request: ItemCreateRequestDto
    ): ApiResponseDto<ItemResponseDto>

    @GET("api/items")
    suspend fun getItems():
            ApiResponseDto<PageResponseDto<ItemResponseDto>>
    @PATCH("api/items/{id}")
    suspend fun updateItem(
        @Path("id") itemId: Long,
        @Body request: ItemUpdateRequestDto
    ): ApiResponseDto<ItemResponseDto>

    @DELETE("api/items/{id}")
    suspend fun deleteItem(
        @Path("id") itemId: Long
    ): ApiResponseDto<Unit>
}