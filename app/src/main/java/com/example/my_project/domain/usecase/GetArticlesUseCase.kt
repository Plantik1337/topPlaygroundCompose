package com.example.my_project.domain.usecase

import com.example.my_project.domain.model.Article
import com.example.my_project.domain.repository.ArticleRepository
import javax.inject.Inject

class GetArticlesUseCase @Inject constructor(
    private val repository: ArticleRepository
) {
    suspend operator fun invoke(limit: Int = 20, offset: Int = 0): List<Article> {
        return repository.getArticles(limit, offset)
    }
}


