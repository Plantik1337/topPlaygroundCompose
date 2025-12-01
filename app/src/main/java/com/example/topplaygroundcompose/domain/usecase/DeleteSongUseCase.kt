package com.example.topplaygroundcompose.domain.usecase

import com.example.topplaygroundcompose.domain.repository.MusicRepository
import javax.inject.Inject

class DeleteSongUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(songId: String) {
        repository.deleteSong(songId)
    }
}

