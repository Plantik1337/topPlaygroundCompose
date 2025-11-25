package com.example.my_project.data.remote.api

import com.example.my_project.data.remote.dto.ArticlesResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface SpaceflightNewsApi {
    @GET("articles")
    suspend fun getArticles(
        @Query("limit") limit: Int = 20,
        @Query("offset") offset: Int = 0
    ): ArticlesResponseDto
}


