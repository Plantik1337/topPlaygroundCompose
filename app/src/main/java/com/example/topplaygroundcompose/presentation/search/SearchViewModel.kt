package com.example.topplaygroundcompose.presentation.search

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.topplaygroundcompose.R
import com.example.topplaygroundcompose.domain.model.Song
import com.example.topplaygroundcompose.domain.usecase.IsSongSavedUseCase
import com.example.topplaygroundcompose.domain.usecase.SaveSongUseCase
import com.example.topplaygroundcompose.domain.usecase.SearchSongsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchSongsUseCase: SearchSongsUseCase,
    private val saveSongUseCase: SaveSongUseCase,
    private val isSongSavedUseCase: IsSongSavedUseCase,
    @ApplicationContext private val context: Context
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()
    
    fun searchSongs(query: String, token: String) {
        if (query.isBlank()) {
            _uiState.value = _uiState.value.copy(
                songs = emptyList(),
                isLoading = false,
                error = null
            )
            return
        }
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            searchSongsUseCase(query, token).fold(
                onSuccess = { songs ->
                    val songsWithSavedStatus = songs.map { song ->
                        val isSaved = isSongSavedUseCase(song.id)
                        song to isSaved
                    }
                    _uiState.value = _uiState.value.copy(
                        songs = songsWithSavedStatus.map { it.first },
                        savedStatusMap = songsWithSavedStatus.associate { it.first.id to it.second },
                        isLoading = false,
                        error = null
                    )
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = error.message ?: context.getString(R.string.unknown_error)
                    )
                }
            )
        }
    }
    
    fun saveSong(song: Song) {
        viewModelScope.launch {
            saveSongUseCase(song)
            _uiState.value = _uiState.value.copy(
                savedStatusMap = _uiState.value.savedStatusMap + (song.id to true)
            )
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class SearchUiState(
    val songs: List<Song> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val savedStatusMap: Map<String, Boolean> = emptyMap()
)

