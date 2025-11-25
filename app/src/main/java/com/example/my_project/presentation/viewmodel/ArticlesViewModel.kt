package com.example.my_project.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.my_project.domain.model.Article
import com.example.my_project.domain.usecase.GetArticlesUseCase
import com.example.my_project.domain.usecase.IsFavoriteUseCase
import com.example.my_project.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArticlesViewModel @Inject constructor(
    private val getArticlesUseCase: GetArticlesUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ArticlesUiState())
    val uiState: StateFlow<ArticlesUiState> = _uiState.asStateFlow()

    init {
        loadArticles()
    }

    fun loadArticles() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val articles = getArticlesUseCase()
                _uiState.value = _uiState.value.copy(
                    articles = articles,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error"
                )
            }
        }
    }

    fun toggleFavorite(article: Article) {
        viewModelScope.launch {
            try {
                val isFavorite = toggleFavoriteUseCase(article)
                updateArticleFavoriteStatus(article.id, isFavorite)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message ?: "Failed to toggle favorite"
                )
            }
        }
    }

    fun checkFavoriteStatus(articleId: Int) {
        viewModelScope.launch {
            try {
                val isFavorite = isFavoriteUseCase(articleId)
                updateArticleFavoriteStatus(articleId, isFavorite)
            } catch (e: Exception) {
            }
        }
    }

    private val _favoriteStatusMap = MutableStateFlow<Map<Int, Boolean>>(emptyMap())
    val favoriteStatusMap: StateFlow<Map<Int, Boolean>> = _favoriteStatusMap.asStateFlow()

    private fun updateArticleFavoriteStatus(articleId: Int, isFavorite: Boolean) {
        _favoriteStatusMap.value = _favoriteStatusMap.value.toMutableMap().apply {
            put(articleId, isFavorite)
        }
    }

    fun getFavoriteStatus(articleId: Int): Boolean {
        return _favoriteStatusMap.value[articleId] ?: false
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class ArticlesUiState(
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

