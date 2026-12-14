package com.animes.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.animes.app.data.local.converters.DateConverter
import com.animes.app.data.local.converters.ListConverter
import androidx.room.TypeConverters
import java.util.Date

@Entity(tableName = "providers")
@TypeConverters(DateConverter::class, ListConverter::class)
data class ProviderEntity(
    @PrimaryKey val id: String,
    val name: String,
    val url: String,
    val type: String,
    val isActive: Boolean,
    val lastChecked: Date?,
    val errorMessage: String?,
    val supportedQualities: List<String>?
)