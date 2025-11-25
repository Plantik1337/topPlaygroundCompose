package com.example.my_project.domain.usecase

import com.example.my_project.domain.model.Article
import com.example.my_project.domain.repository.ArticleRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: ArticleRepository
) {
    suspend operator fun invoke(article: Article): Boolean {
        val isFavorite = repository.isFavorite(article.id)
        if (isFavorite) {
            repository.removeFromFavorites(article.id)
            return false
        } else {
            repository.addToFavorites(article)
            return true
        }
    }
}


