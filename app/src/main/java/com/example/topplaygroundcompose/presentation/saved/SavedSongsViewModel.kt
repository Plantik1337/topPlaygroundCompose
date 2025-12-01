package com.example.topplaygroundcompose.presentation.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.topplaygroundcompose.domain.model.Song
import com.example.topplaygroundcompose.domain.usecase.DeleteSongUseCase
import com.example.topplaygroundcompose.domain.usecase.GetSavedSongsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SavedSongsViewModel @Inject constructor(
    private val getSavedSongsUseCase: GetSavedSongsUseCase,
    private val deleteSongUseCase: DeleteSongUseCase
) : ViewModel() {
    
    val savedSongs: StateFlow<List<Song>> = getSavedSongsUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    fun deleteSong(songId: String) {
        viewModelScope.launch {
            deleteSongUseCase(songId)
        }
    }
}

