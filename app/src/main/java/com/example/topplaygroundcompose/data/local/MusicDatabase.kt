package com.example.topplaygroundcompose.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.topplaygroundcompose.data.local.dao.SavedSongDao
import com.example.topplaygroundcompose.data.local.entity.SavedSongEntity

@Database(
    entities = [SavedSongEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MusicDatabase : RoomDatabase() {
    abstract fun savedSongDao(): SavedSongDao
}

