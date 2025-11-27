package com.example.topplaygroundcompose.ui.publicmatches

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.topplaygroundcompose.R
import com.example.topplaygroundcompose.data.model.PublicMatch
import com.example.topplaygroundcompose.domain.repository.MatchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PublicMatchesUiState(
    val matches: List<PublicMatch> = emptyList(),
    val isLoading: Boolean = false,
    @StringRes val errorMessageResId: Int? = null
)

@HiltViewModel
class PublicMatchesViewModel @Inject constructor(
    private val repository: MatchRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PublicMatchesUiState(isLoading = true))
    val uiState: StateFlow<PublicMatchesUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessageResId = null)
            runCatching {
                repository.getPublicMatches()
            }.onSuccess { matches ->
                _uiState.value = PublicMatchesUiState(matches = matches, isLoading = false)
            }.onFailure {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessageResId = R.string.error_public_matches_load
                )
            }
        }
    }
}

