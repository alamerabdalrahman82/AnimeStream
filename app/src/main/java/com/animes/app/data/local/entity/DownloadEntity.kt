package com.animes.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.animes.app.data.local.converters.DateConverter
import androidx.room.TypeConverters
import java.util.Date

@Entity(tableName = "downloads")
@TypeConverters(DateConverter::class)
data class DownloadEntity(
    @PrimaryKey val id: Int,
    val animeId: Int,
    val episodeNumber: Int,
    val title: String?,
    val url: String,
    val quality: String?,
    val filePath: String?,
    val totalBytes: Long,
    val downloadedBytes: Long,
    val status: String,
    val createdAt: Date?,
    val completedAt: Date?
)