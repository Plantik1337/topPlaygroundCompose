package com.example.topplaygroundcompose.domain.repository

import com.example.topplaygroundcompose.domain.model.Song
import kotlinx.coroutines.flow.Flow

interface MusicRepository {
    suspend fun searchSongs(query: String, token: String): Result<List<Song>>
    fun getAllSavedSongs(): Flow<List<Song>>
    suspend fun saveSong(song: Song)
    suspend fun deleteSong(songId: String)
    suspend fun isSongSaved(songId: String): Boolean
}

