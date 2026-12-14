package com.animes.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.animes.app.data.local.entity.AnimeEntity
import java.util.Date
import kotlinx.coroutines.flow.Flow

@Dao
interface AnimeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(anime: AnimeEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(animes: List<AnimeEntity>)

    @Update
    suspend fun update(anime: AnimeEntity)

    @Query("DELETE FROM anime WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("DELETE FROM anime")
    suspend fun deleteAll()

    @Query("SELECT * FROM anime WHERE id = :id")
    suspend fun getById(id: Int): AnimeEntity?

    @Query("SELECT * FROM anime WHERE isFavorite = 1")
    fun getFavorites(): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime WHERE isWatchLater = 1")
    fun getWatchLater(): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime WHERE userStatus = :status")
    fun getByUserStatus(status: String): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime WHERE lastWatchedEpisode > 0 ORDER BY lastUpdated DESC")
    fun getContinueWatching(): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime WHERE status = :status")
    fun getByStatus(status: String): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime WHERE type = :type")
    fun getByType(type: String): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime WHERE origin = :origin")
    fun getByOrigin(origin: String): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime WHERE titleArabic LIKE :query OR titleEnglish LIKE :query OR titleJapanese LIKE :query")
    fun search(query: String): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime ORDER BY year DESC LIMIT :limit")
    fun getLatest(limit: Int): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime ORDER BY rating DESC LIMIT :limit")
    fun getTopRated(limit: Int): Flow<List<AnimeEntity>>

    @Query("SELECT * FROM anime ORDER BY lastUpdated DESC LIMIT :limit")
    fun getTrending(limit: Int): Flow<List<AnimeEntity>>

    @Query("UPDATE anime SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavorite(id: Int, isFavorite: Boolean)

    @Query("UPDATE anime SET isWatchLater = :isWatchLater WHERE id = :id")
    suspend fun updateWatchLater(id: Int, isWatchLater: Boolean)

    @Query("UPDATE anime SET userStatus = :status, lastUpdated = :date WHERE id = :id")
    suspend fun updateUserStatus(id: Int, status: String?, date: Date?)

    @Query("UPDATE anime SET lastWatchedEpisode = :episode, lastWatchedPositionMs = :position, lastUpdated = :date WHERE id = :id")
    suspend fun updateWatchProgress(id: Int, episode: Int, position: Long, date: Date?)
}