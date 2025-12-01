package com.example.topplaygroundcompose.domain.usecase

import com.example.topplaygroundcompose.domain.model.Song
import com.example.topplaygroundcompose.domain.repository.MusicRepository
import javax.inject.Inject

class SearchSongsUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    suspend operator fun invoke(query: String, token: String): Result<List<Song>> {
        if (query.isBlank()) {
            return Result.success(emptyList())
        }
        return repository.searchSongs(query, token)
    }
}

