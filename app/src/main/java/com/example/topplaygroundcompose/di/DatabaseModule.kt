package com.example.topplaygroundcompose.di

import android.content.Context
import androidx.room.Room
import com.example.topplaygroundcompose.data.local.AppDatabase
import com.example.topplaygroundcompose.data.local.dao.SavedMatchDao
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
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "open_dota.db"
        ).build()
    }

    @Provides
    fun provideSavedMatchDao(
        database: AppDatabase
    ): SavedMatchDao = database.savedMatchDao()
}

