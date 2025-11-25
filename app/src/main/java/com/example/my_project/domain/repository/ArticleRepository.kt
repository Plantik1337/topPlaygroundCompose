package com.example.my_project.domain.repository

import com.example.my_project.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface ArticleRepository {
    suspend fun getArticles(limit: Int = 20, offset: Int = 0): List<Article>
    fun getFavoriteArticles(): Flow<List<Article>>
    suspend fun isFavorite(id: Int): Boolean
    suspend fun addToFavorites(article: Article)
    suspend fun removeFromFavorites(id: Int)
}


