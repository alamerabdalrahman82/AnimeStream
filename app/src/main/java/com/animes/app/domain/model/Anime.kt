package com.animes.app.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.animes.app.data.local.converters.DateConverter
import com.animes.app.data.local.converters.ListConverter
import java.util.Date

data class Anime(
    @PrimaryKey val id: Int = 0,
    val titleArabic: String? = null,
    val titleEnglish: String? = null,
    val titleJapanese: String? = null,
    val alternativeTitles: List<String>? = null,
    val posterUrl: String? = null,
    val bannerUrl: String? = null,
    val description: String? = null,
    val genres: List<String>? = null,
    val year: Int? = null,
    val releaseDate: Date? = null,
    val studio: String? = null,
    val author: String? = null,
    val director: String? = null,
    val seasonsCount: Int = 0,
    val episodesCount: Int = 0,
    val durationMinutes: Int? = null,
    val status: String? = null,
    val rating: Float? = null,
    val rank: Int? = null,
    val characters: List<String>? = null,
    val voiceActors: List<String>? = null,
    val similarAnime: List<Int>? = null,
    val relatedSeasons: List<Int>? = null,
    val relatedMovies: List<Int>? = null,
    val type: String? = null, // TV, Movie, OVA, ONA, Special, Short, Classic
    val origin: String? = null, // Japanese, Chinese (Donghua), Korean
    val watchOrder: String? = null, // release, chronological, suggested
    val isFavorite: Boolean = false,
    val isWatchLater: Boolean = false,
    val userStatus: String? = null, // watching, completed, dropped, plan_to_watch, not_watched
    val lastWatchedEpisode: Int = 0,
    val lastWatchedPositionMs: Long = 0,
    val lastUpdated: Date? = null
)

data class Season(
    val id: Int = 0,
    val animeId: Int,
    val seasonNumber: Int,
    val title: String? = null,
    val episodesCount: Int = 0,
    val releaseDate: Date? = null,
    val posterUrl: String? = null
)

data class Episode(
    val id: Int = 0,
    val animeId: Int,
    val seasonNumber: Int = 1,
    val episodeNumber: Int,
    val title: String? = null,
    val thumbnailUrl: String? = null,
    val releaseDate: Date? = null,
    val durationMinutes: Int? = null,
    val isNew: Boolean = false,
    val isWatched: Boolean = false,
    val watchPositionMs: Long = 0,
    val downloadUrl: String? = null,
    val subtitleUrls: List<String>? = null,
    val audioTracks: List<String>? = null,
    val qualities: List<String>? = null,
    val providerId: String? = null,
    val providerName: String? = null
)

data class DownloadItem(
    val id: Int = 0,
    val animeId: Int,
    val episodeNumber: Int,
    val title: String? = null,
    val url: String,
    val quality: String? = null,
    val filePath: String? = null,
    val totalBytes: Long = 0,
    val downloadedBytes: Long = 0,
    val status: String = "pending", // pending, downloading, completed, failed, paused
    val createdAt: Date? = null,
    val completedAt: Date? = null
)

data class WatchHistory(
    val id: Int = 0,
    val animeId: Int,
    val episodeNumber: Int,
    val positionMs: Long = 0,
    val durationMs: Long = 0,
    val watchedAt: Date? = null,
    val isCompleted: Boolean = false
)

data class SearchHistory(
    val id: Int = 0,
    val query: String,
    val searchedAt: Date? = null
)

data class Provider(
    val id: String,
    val name: String,
    val url: String,
    val type: String,
    val isActive: Boolean = true,
    val lastChecked: Date? = null,
    val errorMessage: String? = null,
    val supportedQualities: List<String>? = null
)