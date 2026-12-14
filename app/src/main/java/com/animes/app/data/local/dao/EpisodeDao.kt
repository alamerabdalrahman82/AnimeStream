package com.animes.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.animes.app.data.local.entity.EpisodeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EpisodeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(episode: EpisodeEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(episodes: List<EpisodeEntity>)

    @Query("DELETE FROM episodes WHERE animeId = :animeId")
    suspend fun deleteByAnime(animeId: Int)

    @Query("SELECT * FROM episodes WHERE animeId = :animeId ORDER BY seasonNumber ASC, episodeNumber ASC")
    fun getByAnime(animeId: Int): Flow<List<EpisodeEntity>>

    @Query("SELECT * FROM episodes WHERE animeId = :animeId AND episodeNumber = :episodeNumber")
    suspend fun getByNumber(animeId: Int, episodeNumber: Int): EpisodeEntity?

    @Query("UPDATE episodes SET isWatched = :isWatched WHERE animeId = :animeId AND episodeNumber = :episodeNumber")
    suspend fun updateWatched(animeId: Int, episodeNumber: Int, isWatched: Boolean)

    @Query("UPDATE episodes SET watchPositionMs = :position WHERE animeId = :animeId AND episodeNumber = :episodeNumber")
    suspend fun updatePosition(animeId: Int, episodeNumber: Int, position: Long)
}