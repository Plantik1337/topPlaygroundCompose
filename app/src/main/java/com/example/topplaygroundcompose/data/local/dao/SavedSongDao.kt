package com.example.topplaygroundcompose.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.topplaygroundcompose.data.local.entity.SavedSongEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedSongDao {
    @Query("SELECT * FROM saved_songs ORDER BY savedAt DESC")
    fun getAllSavedSongs(): Flow<List<SavedSongEntity>>
    
    @Query("SELECT * FROM saved_songs WHERE id = :id")
    suspend fun getSongById(id: String): SavedSongEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSong(song: SavedSongEntity)
    
    @Query("DELETE FROM saved_songs WHERE id = :id")
    suspend fun deleteSong(id: String)
    
    @Query("SELECT EXISTS(SELECT 1 FROM saved_songs WHERE id = :id)")
    suspend fun isSongSaved(id: String): Boolean
}

