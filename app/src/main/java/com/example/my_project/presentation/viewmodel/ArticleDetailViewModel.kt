package com.example.my_project.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.my_project.domain.model.Article
import com.example.my_project.domain.usecase.IsFavoriteUseCase
import com.example.my_project.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ArticleDetailViewModel @Inject constructor(
    private val isFavoriteUseCase: IsFavoriteUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite.asStateFlow()

    fun checkFavoriteStatus(articleId: Int) {
        viewModelScope.launch {
            try {
                _isFavorite.value = isFavoriteUseCase(articleId)
            } catch (e: Exception) {
            }
        }
    }

    fun toggleFavorite(article: Article) {
        viewModelScope.launch {
            try {
                _isFavorite.value = toggleFavoriteUseCase(article)
            } catch (e: Exception) {
            }
        }
    }
}


