package com.example.topplaygroundcompose.data.remote.dto

import com.squareup.moshi.Json

data class PublicMatchDto(
    @Json(name = "match_id") val matchId: Long,
    @Json(name = "radiant_name") val radiantName: String?,
    @Json(name = "dire_name") val direName: String?,
    @Json(name = "radiant_score") val radiantScore: Int?,
    @Json(name = "dire_score") val direScore: Int?,
    @Json(name = "avg_mmr") val averageMmr: Int?,
    @Json(name = "duration") val durationSeconds: Int?,
    @Json(name = "start_time") val startTimeEpochSeconds: Long?,
    @Json(name = "league_name") val leagueName: String?,
    @Json(name = "radiant_win") val radiantWin: Boolean?
)

