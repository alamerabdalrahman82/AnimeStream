package com.animes.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.animes.app.data.local.entity.SeasonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SeasonDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(season: SeasonEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(seasons: List<SeasonEntity>)

    @Query("DELETE FROM seasons WHERE animeId = :animeId")
    suspend fun deleteByAnime(animeId: Int)

    @Query("SELECT * FROM seasons WHERE animeId = :animeId ORDER BY seasonNumber ASC")
    fun getByAnime(animeId: Int): Flow<List<SeasonEntity>>

    @Query("SELECT * FROM seasons WHERE id = :id")
    suspend fun getById(id: Int): SeasonEntity?
}