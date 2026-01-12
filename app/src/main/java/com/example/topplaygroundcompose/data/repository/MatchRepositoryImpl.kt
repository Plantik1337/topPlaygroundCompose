package com.example.topplaygroundcompose.data.repository

import com.example.topplaygroundcompose.data.local.dao.SavedMatchDao
import com.example.topplaygroundcompose.data.mapper.toDomain
import com.example.topplaygroundcompose.data.mapper.toEntity
import com.example.topplaygroundcompose.data.model.MatchDetail
import com.example.topplaygroundcompose.data.model.PublicMatch
import com.example.topplaygroundcompose.data.model.SavedMatch
import com.example.topplaygroundcompose.data.remote.OpenDotaApi
import com.example.topplaygroundcompose.domain.repository.MatchRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Singleton
class MatchRepositoryImpl @Inject constructor(
    private val api: OpenDotaApi,
    private val savedMatchDao: SavedMatchDao
) : MatchRepository {

    override suspend fun getPublicMatches(): List<PublicMatch> {
        return api.getPublicMatches().map { it.toDomain() }
    }

    override suspend fun getMatchDetail(matchId: Long): MatchDetail {
        return api.getMatchDetail(matchId).toDomain()
    }

    override suspend fun saveMatch(detail: MatchDetail) {
        savedMatchDao.upsert(detail.toEntity())
    }

    override suspend fun removeMatch(matchId: Long) {
        savedMatchDao.deleteById(matchId)
    }

    override fun observeSavedMatches(): Flow<List<SavedMatch>> {
        return savedMatchDao.getSavedMatches().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun observeSavedMatch(matchId: Long): Flow<SavedMatch?> {
        return savedMatchDao.observeMatch(matchId).map { entity ->
            entity?.toDomain()
        }
    }
}

