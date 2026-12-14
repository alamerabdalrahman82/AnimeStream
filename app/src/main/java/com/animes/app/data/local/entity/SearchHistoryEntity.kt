package com.animes.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.animes.app.data.local.converters.DateConverter
import androidx.room.TypeConverters
import java.util.Date

@Entity(tableName = "search_history")
@TypeConverters(DateConverter::class)
data class SearchHistoryEntity(
    @PrimaryKey val id: Int,
    val query: String,
    val searchedAt: Date?
)