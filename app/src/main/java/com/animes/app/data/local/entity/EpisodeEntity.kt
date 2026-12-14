package com.animes.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.animes.app.data.local.converters.DateConverter
import com.animes.app.data.local.converters.ListConverter
import androidx.room.TypeConverters
import java.util.Date

@Entity(
    tableName = "episodes",
    foreignKeys = [
        ForeignKey(
            entity = AnimeEntity::class,
            parentColumns = ["id"],
            childColumns = ["animeId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["animeId", "episodeNumber"], unique = true)]
)
@TypeConverters(DateConverter::class, ListConverter::class)
data class EpisodeEntity(
    @PrimaryKey val id: Int,
    val animeId: Int,
    val seasonNumber: Int,
    val episodeNumber: Int,
    val title: String?,
    val thumbnailUrl: String?,
    val releaseDate: Date?,
    val durationMinutes: Int?,
    val isNew: Boolean,
    val isWatched: Boolean,
    val watchPositionMs: Long,
    val downloadUrl: String?,
    val subtitleUrls: List<String>?,
    val audioTracks: List<String>?,
    val qualities: List<String>?,
    val providerId: String?,
    val providerName: String?
)