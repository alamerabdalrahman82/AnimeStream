package com.animes.app.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.animes.app.data.local.dao.AnimeDao
import com.animes.app.data.local.dao.DownloadDao
import com.animes.app.data.local.dao.EpisodeDao
import com.animes.app.data.local.dao.ProviderDao
import com.animes.app.data.local.dao.SearchHistoryDao
import com.animes.app.data.local.dao.SeasonDao
import com.animes.app.data.local.dao.WatchHistoryDao
import com.animes.app.data.local.entity.AnimeEntity
import com.animes.app.data.local.entity.DownloadEntity
import com.animes.app.data.local.entity.EpisodeEntity
import com.animes.app.data.local.entity.ProviderEntity
import com.animes.app.data.local.entity.SearchHistoryEntity
import com.animes.app.data.local.entity.SeasonEntity
import com.animes.app.data.local.entity.WatchHistoryEntity
import javax.inject.Singleton
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Database(
    entities = [
        AnimeEntity::class,
        SeasonEntity::class,
        EpisodeEntity::class,
        DownloadEntity::class,
        WatchHistoryEntity::class,
        SearchHistoryEntity::class,
        ProviderEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun animeDao(): AnimeDao
    abstract fun seasonDao(): SeasonDao
    abstract fun episodeDao(): EpisodeDao
    abstract fun downloadDao(): DownloadDao
    abstract fun watchHistoryDao(): WatchHistoryDao
    abstract fun searchHistoryDao(): SearchHistoryDao
    abstract fun providerDao(): ProviderDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "anime_stream_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun provideAnimeDao(db: AppDatabase): AnimeDao = db.animeDao()

    @Provides
    @Singleton
    fun provideSeasonDao(db: AppDatabase): SeasonDao = db.seasonDao()

    @Provides
    @Singleton
    fun provideEpisodeDao(db: AppDatabase): EpisodeDao = db.episodeDao()

    @Provides
    @Singleton
    fun provideDownloadDao(db: AppDatabase): DownloadDao = db.downloadDao()

    @Provides
    @Singleton
    fun provideWatchHistoryDao(db: AppDatabase): WatchHistoryDao = db.watchHistoryDao()

    @Provides
    @Singleton
    fun provideSearchHistoryDao(db: AppDatabase): SearchHistoryDao = db.searchHistoryDao()

    @Provides
    @Singleton
    fun provideProviderDao(db: AppDatabase): ProviderDao = db.providerDao()
}