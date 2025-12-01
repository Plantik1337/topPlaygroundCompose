package com.example.topplaygroundcompose.data.remote

import com.example.topplaygroundcompose.data.remote.dto.AppleMusicSearchResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface AppleMusicApi {
    @GET("catalog/us/search")
    suspend fun searchSongs(
        @Header("Authorization") authorization: String,
        @Query("term") term: String,
        @Query("types") types: String = "songs",
        @Query("limit") limit: Int = 20
    ): AppleMusicSearchResponse
}

