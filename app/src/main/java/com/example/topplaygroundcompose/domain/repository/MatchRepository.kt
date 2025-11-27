package com.example.topplaygroundcompose.domain.repository

import com.example.topplaygroundcompose.data.model.MatchDetail
import com.example.topplaygroundcompose.data.model.PublicMatch
import com.example.topplaygroundcompose.data.model.SavedMatch
import kotlinx.coroutines.flow.Flow

interface MatchRepository {
    suspend fun getPublicMatches(): List<PublicMatch>
    suspend fun getMatchDetail(matchId: Long): MatchDetail
    suspend fun saveMatch(detail: MatchDetail)
    suspend fun removeMatch(matchId: Long)
    fun observeSavedMatches(): Flow<List<SavedMatch>>
    fun observeSavedMatch(matchId: Long): Flow<SavedMatch?>
}

