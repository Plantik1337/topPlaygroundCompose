package com.example.topplaygroundcompose.data.model

data class PublicMatch(
    val matchId: Long,
    val radiantName: String?,
    val direName: String?,
    val radiantScore: Int?,
    val direScore: Int?,
    val averageMmr: Int?,
    val durationSeconds: Int?,
    val startTimeEpochSeconds: Long?,
    val leagueName: String?,
    val radiantWin: Boolean?
)

data class MatchDetail(
    val matchId: Long,
    val radiantName: String?,
    val direName: String?,
    val radiantScore: Int?,
    val direScore: Int?,
    val averageMmr: Int?,
    val durationSeconds: Int?,
    val startTimeEpochSeconds: Long?,
    val leagueName: String?,
    val radiantWin: Boolean?,
    val gameMode: Int?,
    val lobbyType: Int?,
    val clusterId: Int?,
    val replayUrl: String?
)

data class SavedMatch(
    val matchId: Long,
    val radiantName: String?,
    val direName: String?,
    val radiantScore: Int?,
    val direScore: Int?,
    val averageMmr: Int?,
    val durationSeconds: Int?,
    val startTimeEpochSeconds: Long?,
    val leagueName: String?,
    val radiantWin: Boolean?,
    val savedAtEpochMillis: Long
)

