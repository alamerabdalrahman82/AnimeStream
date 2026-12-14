package com.animes.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import com.animes.app.data.local.converters.DateConverter
import androidx.room.TypeConverters
import java.util.Date

@Entity(
    tableName = "seasons",
    foreignKeys = [
        ForeignKey(
            entity = AnimeEntity::class,
            parentColumns = ["id"],
            childColumns = ["animeId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
@TypeConverters(DateConverter::class)
data class SeasonEntity(
    @PrimaryKey val id: Int,
    val animeId: Int,
    val seasonNumber: Int,
    val title: String?,
    val episodesCount: Int,
    val releaseDate: Date?,
    val posterUrl: String?
)