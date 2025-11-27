package com.example.topplaygroundcompose.data.mapper

import com.example.topplaygroundcompose.data.local.entity.SavedMatchEntity
import com.example.topplaygroundcompose.data.model.MatchDetail
import com.example.topplaygroundcompose.data.model.PublicMatch
import com.example.topplaygroundcompose.data.model.SavedMatch
import com.example.topplaygroundcompose.data.remote.dto.MatchDetailDto
import com.example.topplaygroundcompose.data.remote.dto.PublicMatchDto

fun PublicMatchDto.toDomain(): PublicMatch = PublicMatch(
    matchId = matchId,
    radiantName = radiantName,
    direName = direName,
    radiantScore = radiantScore,
    direScore = direScore,
    averageMmr = averageMmr,
    durationSeconds = durationSeconds,
    startTimeEpochSeconds = startTimeEpochSeconds,
    leagueName = leagueName,
    radiantWin = radiantWin
)

fun MatchDetailDto.toDomain(): MatchDetail = MatchDetail(
    matchId = matchId,
    radiantName = radiantName,
    direName = direName,
    radiantScore = radiantScore,
    direScore = direScore,
    averageMmr = averageMmr,
    durationSeconds = durationSeconds,
    startTimeEpochSeconds = startTimeEpochSeconds,
    leagueName = leagueName,
    radiantWin = radiantWin,
    gameMode = gameMode,
    lobbyType = lobbyType,
    clusterId = clusterId,
    replayUrl = replayUrl
)

fun MatchDetail.toEntity(): SavedMatchEntity = SavedMatchEntity(
    matchId = matchId,
    radiantName = radiantName,
    direName = direName,
    radiantScore = radiantScore,
    direScore = direScore,
    radiantWin = radiantWin,
    averageMmr = averageMmr,
    durationSeconds = durationSeconds,
    startTimeEpochSeconds = startTimeEpochSeconds,
    leagueName = leagueName,
    savedAtEpochMillis = System.currentTimeMillis()
)

fun SavedMatchEntity.toDomain(): SavedMatch = SavedMatch(
    matchId = matchId,
    radiantName = radiantName,
    direName = direName,
    radiantScore = radiantScore,
    direScore = direScore,
    averageMmr = averageMmr,
    durationSeconds = durationSeconds,
    startTimeEpochSeconds = startTimeEpochSeconds,
    leagueName = leagueName,
    radiantWin = radiantWin,
    savedAtEpochMillis = savedAtEpochMillis
)

