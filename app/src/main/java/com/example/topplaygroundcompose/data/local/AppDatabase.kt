package com.example.topplaygroundcompose.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.topplaygroundcompose.data.local.dao.SavedMatchDao
import com.example.topplaygroundcompose.data.local.entity.SavedMatchEntity

@Database(
    entities = [SavedMatchEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun savedMatchDao(): SavedMatchDao
}

