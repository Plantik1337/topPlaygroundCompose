package com.example.topplaygroundcompose.data.repository

import com.example.topplaygroundcompose.data.local.dao.SavedSongDao
import com.example.topplaygroundcompose.data.mapper.toDomain
import com.example.topplaygroundcompose.data.mapper.toEntity
import com.example.topplaygroundcompose.data.remote.AppleMusicApi
import com.example.topplaygroundcompose.domain.model.Song
import com.example.topplaygroundcompose.domain.repository.MusicRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MusicRepositoryImpl @Inject constructor(
    private val api: AppleMusicApi,
    private val savedSongDao: SavedSongDao
) : MusicRepository {
    
    override suspend fun searchSongs(query: String, token: String): Result<List<Song>> {
        return try {
            val response = api.searchSongs(
                authorization = "Bearer $token",
                term = query
            )
            val songs = response.results?.songs?.data?.map { it.toDomain() } ?: emptyList()
            Result.success(songs)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override fun getAllSavedSongs(): Flow<List<Song>> {
        return savedSongDao.getAllSavedSongs().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun saveSong(song: Song) {
        savedSongDao.insertSong(song.toEntity())
    }
    
    override suspend fun deleteSong(songId: String) {
        savedSongDao.deleteSong(songId)
    }
    
    override suspend fun isSongSaved(songId: String): Boolean {
        return savedSongDao.isSongSaved(songId)
    }
}

