package com.example.topplaygroundcompose.data.remote
import com.example.topplaygroundcompose.data.remote.dto.MatchDetailDto
import com.example.topplaygroundcompose.data.remote.dto.PublicMatchDto
import retrofit2.http.GET
import retrofit2.http.Path

interface OpenDotaApi {
    @GET("publicMatches")
    suspend fun getPublicMatches(): List<PublicMatchDto>

    @GET("matches/{matchId}")
    suspend fun getMatchDetail(@Path("matchId") matchId: Long): MatchDetailDto
}

