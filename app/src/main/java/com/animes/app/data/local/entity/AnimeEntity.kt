package com.animes.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.animes.app.data.local.converters.DateConverter
import com.animes.app.data.local.converters.ListConverter
import androidx.room.TypeConverters
import java.util.Date

@Entity(tableName = "anime")
@TypeConverters(DateConverter::class, ListConverter::class)
data class AnimeEntity(
    @PrimaryKey val id: Int,
    val titleArabic: String?,
    val titleEnglish: String?,
    val titleJapanese: String?,
    val alternativeTitles: List<String>?,
    val posterUrl: String?,
    val bannerUrl: String?,
    val description: String?,
    val genres: List<String>?,
    val year: Int?,
    val releaseDate: Date?,
    val studio: String?,
    val author: String?,
    val director: String?,
    val seasonsCount: Int,
    val episodesCount: Int,
    val durationMinutes: Int?,
    val status: String?,
    val rating: Float?,
    val rank: Int?,
    val characters: List<String>?,
    val voiceActors: List<String>?,
    val similarAnime: List<Int>?,
    val relatedSeasons: List<Int>?,
    val relatedMovies: List<Int>?,
    val type: String?,
    val origin: String?,
    val watchOrder: String?,
    val isFavorite: Boolean,
    val isWatchLater: Boolean,
    val userStatus: String?,
    val lastWatchedEpisode: Int,
    val lastWatchedPositionMs: Long,
    val lastUpdated: Date?
)