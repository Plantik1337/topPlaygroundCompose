package com.example.my_project.data.mapper

import com.example.my_project.data.local.entity.FavoriteArticleEntity
import com.example.my_project.data.remote.dto.ArticleDto
import com.example.my_project.domain.model.Article

fun ArticleDto.toDomain(): Article {
    return Article(
        id = id,
        title = title ?: Article.DEFAULT_TITLE,
        url = url ?: Article.DEFAULT_URL,
        imageUrl = imageUrl,
        newsSite = newsSite ?: Article.DEFAULT_NEWS_SITE,
        summary = summary ?: Article.DEFAULT_SUMMARY,
        publishedAt = publishedAt ?: Article.DEFAULT_PUBLISHED_AT
    )
}

fun FavoriteArticleEntity.toDomain(): Article {
    return Article(
        id = id,
        title = title,
        url = url,
        imageUrl = imageUrl,
        newsSite = newsSite,
        summary = summary,
        publishedAt = publishedAt
    )
}

fun Article.toEntity(): FavoriteArticleEntity {
    return FavoriteArticleEntity(
        id = id,
        title = title,
        url = url,
        imageUrl = imageUrl,
        newsSite = newsSite,
        summary = summary,
        publishedAt = publishedAt
    )
}

