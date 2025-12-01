package com.example.topplaygroundcompose.di

import android.content.Context
import androidx.room.Room
import com.example.topplaygroundcompose.data.local.MusicDatabase
import com.example.topplaygroundcompose.data.local.dao.SavedSongDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideMusicDatabase(
        @ApplicationContext context: Context
    ): MusicDatabase {
        return Room.databaseBuilder(
            context,
            MusicDatabase::class.java,
            "music_database"
        ).build()
    }
    
    @Provides
    fun provideSavedSongDao(database: MusicDatabase): SavedSongDao {
        return database.savedSongDao()
    }
}

