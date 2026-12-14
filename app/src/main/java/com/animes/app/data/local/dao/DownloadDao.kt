package com.animes.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.animes.app.data.local.entity.DownloadEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DownloadDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(download: DownloadEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(downloads: List<DownloadEntity>)

    @Update
    suspend fun update(download: DownloadEntity)

    @Query("DELETE FROM downloads WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("DELETE FROM downloads WHERE status = 'completed'")
    suspend fun deleteCompleted()

    @Query("SELECT * FROM downloads ORDER BY createdAt DESC")
    fun getAll(): Flow<List<DownloadEntity>>

    @Query("SELECT * FROM downloads WHERE status = :status")
    fun getByStatus(status: String): Flow<List<DownloadEntity>>

    @Query("SELECT * FROM downloads WHERE animeId = :animeId AND episodeNumber = :episodeNumber")
    suspend fun getByEpisode(animeId: Int, episodeNumber: Int): DownloadEntity?

    @Query("UPDATE downloads SET status = :status, downloadedBytes = :bytes WHERE id = :id")
    suspend fun updateProgress(id: Int, status: String, bytes: Long)

    @Query("UPDATE downloads SET filePath = :path, status = 'completed', completedAt = :date WHERE id = :id")
    suspend fun completeDownload(id: Int, path: String, date: java.util.Date?)
}