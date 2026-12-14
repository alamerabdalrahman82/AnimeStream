package com.animes.app.domain.repository

import com.animes.app.data.local.dao.WatchHistoryDao
import com.animes.app.data.local.entity.WatchHistoryEntity
import com.animes.app.domain.model.WatchHistory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import java.util.Date

class WatchHistoryRepository @Inject constructor(
    private val watchHistoryDao: WatchHistoryDao
) {

    suspend fun insert(history: WatchHistory) {
        val entity = toEntity(history)
        watchHistoryDao.insert(entity)
    }

    suspend fun insertAll(histories: List<WatchHistory>) {
        val entities = histories.map { toEntity(it) }
        watchHistoryDao.insertAll(entities)
    }

    suspend fun update(history: WatchHistory) {
        val entity = toEntity(history)
        watchHistoryDao.update(entity)
    }

    suspend fun delete(id: Int) {
        watchHistoryDao.delete(id)
    }

    suspend fun deleteAll() {
        watchHistoryDao.deleteAll()
    }

    fun getByAnime(animeId: Int): Flow<List<WatchHistory>> {
        return watchHistoryDao.getByAnime(animeId).map { it.map { toModel(it) } }
    }

    fun getAll(): Flow<List<WatchHistory>> {
        return watchHistoryDao.getAll().map { it.map { toModel(it) } }
    }

    suspend fun getByEpisode(animeId: Int, episodeNumber: Int): WatchHistory? {
        val entity = watchHistoryDao.getByEpisode(animeId, episodeNumber)
        return entity?.let { toModel(it) }
    }

    suspend fun updateProgress(animeId: Int, episodeNumber: Int, position: Long, completed: Boolean) {
        watchHistoryDao.updateProgress(animeId, episodeNumber, position, Date(), completed)
    }

    private fun toEntity(history: WatchHistory): WatchHistoryEntity {
        return WatchHistoryEntity(
            id = history.id,
            animeId = history.animeId,
            episodeNumber = history.episodeNumber,
            positionMs = history.positionMs,
            durationMs = history.durationMs,
            watchedAt = history.watchedAt,
            isCompleted = history.isCompleted
        )
    }

    private fun toModel(entity: WatchHistoryEntity): WatchHistory {
        return WatchHistory(
            id = entity.id,
            animeId = entity.animeId,
            episodeNumber = entity.episodeNumber,
            positionMs = entity.positionMs,
            durationMs = entity.durationMs,
            watchedAt = entity.watchedAt,
            isCompleted = entity.isCompleted
        )
    }
}