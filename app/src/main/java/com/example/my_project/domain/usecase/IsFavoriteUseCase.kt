package com.example.my_project.domain.usecase

import com.example.my_project.domain.repository.ArticleRepository
import javax.inject.Inject

class IsFavoriteUseCase @Inject constructor(
    private val repository: ArticleRepository
) {
    suspend operator fun invoke(id: Int): Boolean {
        return repository.isFavorite(id)
    }
}


