package com.example.topplaygroundcompose.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.topplaygroundcompose.data.local.entity.SavedMatchEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedMatchDao {

    @Query("SELECT * FROM saved_matches ORDER BY savedAtEpochMillis DESC")
    fun getSavedMatches(): Flow<List<SavedMatchEntity>>

    @Query("SELECT * FROM saved_matches WHERE matchId = :matchId LIMIT 1")
    fun observeMatch(matchId: Long): Flow<SavedMatchEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(match: SavedMatchEntity)

    @Query("DELETE FROM saved_matches WHERE matchId = :matchId")
    suspend fun deleteById(matchId: Long)
}

