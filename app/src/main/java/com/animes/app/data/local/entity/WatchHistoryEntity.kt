package com.animes.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.animes.app.data.local.converters.DateConverter
import androidx.room.TypeConverters
import java.util.Date

@Entity(
    tableName = "watch_history",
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
@TypeConverters(DateConverter::class)
data class WatchHistoryEntity(
    @PrimaryKey val id: Int,
    val animeId: Int,
    val episodeNumber: Int,
    val positionMs: Long,
    val durationMs: Long,
    val watchedAt: Date?,
    val isCompleted: Boolean
)