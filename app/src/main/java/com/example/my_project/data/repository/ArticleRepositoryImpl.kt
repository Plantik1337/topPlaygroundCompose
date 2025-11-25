package com.example.my_project.data.repository

import com.example.my_project.data.local.dao.FavoriteArticleDao
import com.example.my_project.data.mapper.toDomain
import com.example.my_project.data.mapper.toEntity
import com.example.my_project.data.remote.api.SpaceflightNewsApi
import com.example.my_project.domain.model.Article
import com.example.my_project.domain.repository.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ArticleRepositoryImpl @Inject constructor(
    private val api: SpaceflightNewsApi,
    private val favoriteDao: FavoriteArticleDao
) : ArticleRepository {

    override suspend fun getArticles(limit: Int, offset: Int): List<Article> {
        return api.getArticles(limit, offset).results.map { it.toDomain() }
    }

    override fun getFavoriteArticles(): Flow<List<Article>> {
        return favoriteDao.getAllFavorites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun isFavorite(id: Int): Boolean {
        return favoriteDao.isFavorite(id)
    }

    override suspend fun addToFavorites(article: Article) {
        favoriteDao.insertFavorite(article.toEntity())
    }

    override suspend fun removeFromFavorites(id: Int) {
        favoriteDao.deleteFavorite(id)
    }
}

