package com.example.topplaygroundcompose.domain.usecase

import com.example.topplaygroundcompose.domain.repository.MusicRepository
import javax.inject.Inject

class IsSongSavedUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(songId: String): Boolean {
        return repository.isSongSaved(songId)
    }
}

