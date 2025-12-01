package com.example.topplaygroundcompose.domain.usecase

import com.example.topplaygroundcompose.domain.model.Song
import com.example.topplaygroundcompose.domain.repository.MusicRepository
import javax.inject.Inject

class SaveSongUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(song: Song) {
        repository.saveSong(song)
    }
}

