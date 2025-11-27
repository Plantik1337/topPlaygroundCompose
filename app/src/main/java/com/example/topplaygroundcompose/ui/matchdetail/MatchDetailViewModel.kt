package com.example.topplaygroundcompose.ui.matchdetail

import androidx.annotation.StringRes
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.topplaygroundcompose.R
import com.example.topplaygroundcompose.data.model.MatchDetail
import com.example.topplaygroundcompose.domain.repository.MatchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MatchDetailUiState(
    val match: MatchDetail? = null,
    val isLoading: Boolean = false,
    @StringRes val errorMessageResId: Int? = null
)

@HiltViewModel
class MatchDetailViewModel @Inject constructor(
    private val repository: MatchRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val matchId: Long = checkNotNull(savedStateHandle[MATCH_ID_ARG])

    private val _uiState = MutableStateFlow(MatchDetailUiState(isLoading = true))
    val uiState: StateFlow<MatchDetailUiState> = _uiState.asStateFlow()

    val isSaved: StateFlow<Boolean> = repository.observeSavedMatch(matchId)
        .map { it != null }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false
        )

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessageResId = null)
            runCatching {
                repository.getMatchDetail(matchId)
            }.onSuccess { match ->
                _uiState.value = MatchDetailUiState(match = match, isLoading = false)
            }.onFailure {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessageResId = R.string.error_match_detail_load
                )
            }
        }
    }

    fun toggleSave() {
        val currentMatch = _uiState.value.match ?: return
        viewModelScope.launch {
            if (isSaved.value) {
                repository.removeMatch(matchId)
            } else {
                repository.saveMatch(currentMatch)
            }
        }
    }

    companion object {
        private const val MATCH_ID_ARG = "matchId"
    }
}

