package com.example.topplaygroundcompose.domain.usecase

import com.example.topplaygroundcompose.domain.model.Song
import com.example.topplaygroundcompose.domain.repository.MusicRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSavedSongsUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    operator fun invoke(): Flow<List<Song>> {
        return repository.getAllSavedSongs()
    }
}

