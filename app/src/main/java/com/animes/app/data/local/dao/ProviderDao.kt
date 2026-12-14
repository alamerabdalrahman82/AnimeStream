package com.animes.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.animes.app.data.local.entity.ProviderEntity
import java.util.Date
import kotlinx.coroutines.flow.Flow

@Dao
interface ProviderDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(provider: ProviderEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(providers: List<ProviderEntity>)

    @Update
    suspend fun update(provider: ProviderEntity)

    @Query("DELETE FROM providers WHERE id = :id")
    suspend fun delete(id: String)

    @Query("SELECT * FROM providers WHERE isActive = 1")
    fun getActiveProviders(): Flow<List<ProviderEntity>>

    @Query("SELECT * FROM providers WHERE id = :id")
    suspend fun getById(id: String): ProviderEntity?

    @Query("SELECT * FROM providers ORDER BY name ASC")
    fun getAll(): Flow<List<ProviderEntity>>

    @Query("UPDATE providers SET isActive = :isActive, errorMessage = :error, lastChecked = :date WHERE id = :id")
    suspend fun updateStatus(id: String, isActive: Boolean, error: String?, date: Date?)
}