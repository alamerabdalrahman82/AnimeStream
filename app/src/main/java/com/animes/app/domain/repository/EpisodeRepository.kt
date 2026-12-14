package com.animes.app.domain.repository

import com.animes.app.data.local.dao.EpisodeDao
import com.animes.app.data.local.entity.EpisodeEntity
import com.animes.app.domain.model.Episode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class EpisodeRepository @Inject constructor(
    private val episodeDao: EpisodeDao
) {

    suspend fun insert(episode: Episode) {
        val entity = toEntity(episode)
        episodeDao.insert(entity)
    }

    suspend fun insertAll(episodes: List<Episode>) {
        val entities = episodes.map { toEntity(it) }
        episodeDao.insertAll(entities)
    }

    fun getByAnime(animeId: Int): Flow<List<Episode>> {
        return episodeDao.getByAnime(animeId).map { it.map { toModel(it) } }
    }

    suspend fun getByNumber(animeId: Int, episodeNumber: Int): Episode? {
        val entity = episodeDao.getByNumber(animeId, episodeNumber)
        return entity?.let { toModel(it) }
    }

    suspend fun updateWatched(animeId: Int, episodeNumber: Int, isWatched: Boolean) {
        episodeDao.updateWatched(animeId, episodeNumber, isWatched)
    }

    suspend fun updatePosition(animeId: Int, episodeNumber: Int, position: Long) {
        episodeDao.updatePosition(animeId, episodeNumber, position)
    }

    private fun toEntity(episode: Episode): EpisodeEntity {
        return EpisodeEntity(
            id = episode.id,
            animeId = episode.animeId,
            seasonNumber = episode.seasonNumber,
            episodeNumber = episode.episodeNumber,
            title = episode.title,
            thumbnailUrl = episode.thumbnailUrl,
            releaseDate = episode.releaseDate,
            durationMinutes = episode.durationMinutes,
            isNew = episode.isNew,
            isWatched = episode.isWatched,
            watchPositionMs = episode.watchPositionMs,
            downloadUrl = episode.downloadUrl,
            subtitleUrls = episode.subtitleUrls,
            audioTracks = episode.audioTracks,
            qualities = episode.qualities,
            providerId = episode.providerId,
            providerName = episode.providerName
        )
    }

    private fun toModel(entity: EpisodeEntity): Episode {
        return Episode(
            id = entity.id,
            animeId = entity.animeId,
            seasonNumber = entity.seasonNumber,
            episodeNumber = entity.episodeNumber,
            title = entity.title,
            thumbnailUrl = entity.thumbnailUrl,
            releaseDate = entity.releaseDate,
            durationMinutes = entity.durationMinutes,
            isNew = entity.isNew,
            isWatched = entity.isWatched,
            watchPositionMs = entity.watchPositionMs,
            downloadUrl = entity.downloadUrl,
            subtitleUrls = entity.subtitleUrls,
            audioTracks = entity.audioTracks,
            qualities = entity.qualities,
            providerId = entity.providerId,
            providerName = entity.providerName
        )
    }
}