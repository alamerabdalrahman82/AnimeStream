package com.animes.app.domain.repository

import com.animes.app.data.local.dao.AnimeDao
import com.animes.app.data.local.entity.AnimeEntity
import com.animes.app.domain.model.Anime
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AnimeRepository @Inject constructor(
    private val animeDao: AnimeDao
) {

    suspend fun insert(anime: Anime) {
        val entity = toEntity(anime)
        animeDao.insert(entity)
    }

    suspend fun insertAll(animes: List<Anime>) {
        val entities = animes.map { toEntity(it) }
        animeDao.insertAll(entities)
    }

    suspend fun getById(id: Int): Anime? {
        val entity = animeDao.getById(id)
        return entity?.let { toModel(it) }
    }

    fun getFavorites(): Flow<List<Anime>> {
        return animeDao.getFavorites().map { it.map { toModel(it) } }
    }

    fun getWatchLater(): Flow<List<Anime>> {
        return animeDao.getWatchLater().map { it.map { toModel(it) } }
    }

    fun getByUserStatus(status: String): Flow<List<Anime>> {
        return animeDao.getByUserStatus(status).map { it.map { toModel(it) } }
    }

    fun getContinueWatching(): Flow<List<Anime>> {
        return animeDao.getContinueWatching().map { it.map { toModel(it) } }
    }

    fun getByStatus(status: String): Flow<List<Anime>> {
        return animeDao.getByStatus(status).map { it.map { toModel(it) } }
    }

    fun getByType(type: String): Flow<List<Anime>> {
        return animeDao.getByType(type).map { it.map { toModel(it) } }
    }

    fun getByOrigin(origin: String): Flow<List<Anime>> {
        return animeDao.getByOrigin(origin).map { it.map { toModel(it) } }
    }

    fun search(query: String): Flow<List<Anime>> {
        return animeDao.search("%$query%").map { it.map { toModel(it) } }
    }

    fun getLatest(limit: Int): Flow<List<Anime>> {
        return animeDao.getLatest(limit).map { it.map { toModel(it) } }
    }

    fun getTopRated(limit: Int): Flow<List<Anime>> {
        return animeDao.getTopRated(limit).map { it.map { toModel(it) } }
    }

    fun getTrending(limit: Int): Flow<List<Anime>> {
        return animeDao.getTrending(limit).map { it.map { toModel(it) } }
    }

    suspend fun updateFavorite(id: Int, isFavorite: Boolean) {
        animeDao.updateFavorite(id, isFavorite)
    }

    suspend fun updateWatchLater(id: Int, isWatchLater: Boolean) {
        animeDao.updateWatchLater(id, isWatchLater)
    }

    suspend fun updateUserStatus(id: Int, status: String?) {
        animeDao.updateUserStatus(id, status, java.util.Date())
    }

    suspend fun updateWatchProgress(id: Int, episode: Int, position: Long) {
        animeDao.updateWatchProgress(id, episode, position, java.util.Date())
    }

    private fun toEntity(anime: Anime): AnimeEntity {
        return AnimeEntity(
            id = anime.id,
            titleArabic = anime.titleArabic,
            titleEnglish = anime.titleEnglish,
            titleJapanese = anime.titleJapanese,
            alternativeTitles = anime.alternativeTitles,
            posterUrl = anime.posterUrl,
            bannerUrl = anime.bannerUrl,
            description = anime.description,
            genres = anime.genres,
            year = anime.year,
            releaseDate = anime.releaseDate,
            studio = anime.studio,
            author = anime.author,
            director = anime.director,
            seasonsCount = anime.seasonsCount,
            episodesCount = anime.episodesCount,
            durationMinutes = anime.durationMinutes,
            status = anime.status,
            rating = anime.rating,
            rank = anime.rank,
            characters = anime.characters,
            voiceActors = anime.voiceActors,
            similarAnime = anime.similarAnime,
            relatedSeasons = anime.relatedSeasons,
            relatedMovies = anime.relatedMovies,
            type = anime.type,
            origin = anime.origin,
            watchOrder = anime.watchOrder,
            isFavorite = anime.isFavorite,
            isWatchLater = anime.isWatchLater,
            userStatus = anime.userStatus,
            lastWatchedEpisode = anime.lastWatchedEpisode,
            lastWatchedPositionMs = anime.lastWatchedPositionMs,
            lastUpdated = anime.lastUpdated
        )
    }

    private fun toModel(entity: AnimeEntity): Anime {
        return Anime(
            id = entity.id,
            titleArabic = entity.titleArabic,
            titleEnglish = entity.titleEnglish,
            titleJapanese = entity.titleJapanese,
            alternativeTitles = entity.alternativeTitles,
            posterUrl = entity.posterUrl,
            bannerUrl = entity.bannerUrl,
            description = entity.description,
            genres = entity.genres,
            year = entity.year,
            releaseDate = entity.releaseDate,
            studio = entity.studio,
            author = entity.author,
            director = entity.director,
            seasonsCount = entity.seasonsCount,
            episodesCount = entity.episodesCount,
            durationMinutes = entity.durationMinutes,
            status = entity.status,
            rating = entity.rating,
            rank = entity.rank,
            characters = entity.characters,
            voiceActors = entity.voiceActors,
            similarAnime = entity.similarAnime,
            relatedSeasons = entity.relatedSeasons,
            relatedMovies = entity.relatedMovies,
            type = entity.type,
            origin = entity.origin,
            watchOrder = entity.watchOrder,
            isFavorite = entity.isFavorite,
            isWatchLater = entity.isWatchLater,
            userStatus = entity.userStatus,
            lastWatchedEpisode = entity.lastWatchedEpisode,
            lastWatchedPositionMs = entity.lastWatchedPositionMs,
            lastUpdated = entity.lastUpdated
        )
    }
}