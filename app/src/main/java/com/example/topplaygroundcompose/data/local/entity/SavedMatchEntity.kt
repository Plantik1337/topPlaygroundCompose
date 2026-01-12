package com.example.topplaygroundcompose.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_matches")
data class SavedMatchEntity(
    @PrimaryKey val matchId: Long,
    val radiantName: String?,
    val direName: String?,
    val radiantScore: Int?,
    val direScore: Int?,
    val radiantWin: Boolean?,
    val averageMmr: Int?,
    val durationSeconds: Int?,
    val startTimeEpochSeconds: Long?,
    val leagueName: String?,
    val savedAtEpochMillis: Long
)

