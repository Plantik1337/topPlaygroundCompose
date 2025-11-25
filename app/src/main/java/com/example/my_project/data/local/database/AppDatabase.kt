package com.example.my_project.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.my_project.data.local.dao.FavoriteArticleDao
import com.example.my_project.data.local.entity.FavoriteArticleEntity

@Database(
    entities = [FavoriteArticleEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteArticleDao(): FavoriteArticleDao
}


