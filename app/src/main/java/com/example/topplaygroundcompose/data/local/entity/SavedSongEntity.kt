package com.example.topplaygroundcompose.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_songs")
data class SavedSongEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val artistName: String,
    val albumName: String?,
    val artworkUrl: String?,
    val previewUrl: String?,
    val url: String?,
    val savedAt: Long = System.currentTimeMillis()
)

