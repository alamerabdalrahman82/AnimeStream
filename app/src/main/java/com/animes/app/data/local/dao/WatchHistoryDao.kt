package com.animes.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.animes.app.data.local.entity.WatchHistoryEntity
import java.util.Date
import kotlinx.coroutines.flow.Flow

@Dao
interface WatchHistoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(history: WatchHistoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(histories: List<WatchHistoryEntity>)

    @Update
    suspend fun update(history: WatchHistoryEntity)

    @Query("DELETE FROM watch_history WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("DELETE FROM watch_history")
    suspend fun deleteAll()

    @Query("SELECT * FROM watch_history WHERE animeId = :animeId ORDER BY watchedAt DESC")
    fun getByAnime(animeId: Int): Flow<List<WatchHistoryEntity>>

    @Query("SELECT * FROM watch_history ORDER BY watchedAt DESC")
    fun getAll(): Flow<List<WatchHistoryEntity>>

    @Query("SELECT * FROM watch_history WHERE animeId = :animeId AND episodeNumber = :episodeNumber")
    suspend fun getByEpisode(animeId: Int, episodeNumber: Int): WatchHistoryEntity?

    @Query("UPDATE watch_history SET positionMs = :position, watchedAt = :date, isCompleted = :completed WHERE animeId = :animeId AND episodeNumber = :episodeNumber")
    suspend fun updateProgress(animeId: Int, episodeNumber: Int, position: Long, date: Date?, completed: Boolean)
}