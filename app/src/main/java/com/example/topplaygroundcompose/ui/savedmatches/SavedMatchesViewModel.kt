package com.example.topplaygroundcompose.ui.savedmatches

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.topplaygroundcompose.data.model.SavedMatch
import com.example.topplaygroundcompose.domain.repository.MatchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SavedMatchesUiState(
    val matches: List<SavedMatch> = emptyList()
)

@HiltViewModel
class SavedMatchesViewModel @Inject constructor(
    private val repository: MatchRepository
) : ViewModel() {

    val uiState: StateFlow<SavedMatchesUiState> =
        repository.observeSavedMatches()
            .map { SavedMatchesUiState(matches = it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = SavedMatchesUiState()
            )

    fun delete(matchId: Long) {
        viewModelScope.launch {
            repository.removeMatch(matchId)
        }
    }
}

