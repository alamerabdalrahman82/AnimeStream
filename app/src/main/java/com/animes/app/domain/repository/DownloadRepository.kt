package com.animes.app.domain.repository

import com.animes.app.data.local.dao.DownloadDao
import com.animes.app.data.local.entity.DownloadEntity
import com.animes.app.domain.model.DownloadItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DownloadRepository @Inject constructor(
    private val downloadDao: DownloadDao
) {

    suspend fun insert(download: DownloadItem) {
        val entity = toEntity(download)
        downloadDao.insert(entity)
    }

    suspend fun insertAll(downloads: List<DownloadItem>) {
        val entities = downloads.map { toEntity(it) }
        downloadDao.insertAll(entities)
    }

    suspend fun update(download: DownloadItem) {
        val entity = toEntity(download)
        downloadDao.update(entity)
    }

    suspend fun delete(id: Int) {
        downloadDao.delete(id)
    }

    suspend fun deleteCompleted() {
        downloadDao.deleteCompleted()
    }

    fun getAll(): Flow<List<DownloadItem>> {
        return downloadDao.getAll().map { it.map { toModel(it) } }
    }

    fun getByStatus(status: String): Flow<List<DownloadItem>> {
        return downloadDao.getByStatus(status).map { it.map { toModel(it) } }
    }

    suspend fun getByEpisode(animeId: Int, episodeNumber: Int): DownloadItem? {
        val entity = downloadDao.getByEpisode(animeId, episodeNumber)
        return entity?.let { toModel(it) }
    }

    suspend fun updateProgress(id: Int, status: String, bytes: Long) {
        downloadDao.updateProgress(id, status, bytes)
    }

    suspend fun completeDownload(id: Int, filePath: String) {
        downloadDao.completeDownload(id, filePath, java.util.Date())
    }

    private fun toEntity(download: DownloadItem): DownloadEntity {
        return DownloadEntity(
            id = download.id,
            animeId = download.animeId,
            episodeNumber = download.episodeNumber,
            title = download.title,
            url = download.url,
            quality = download.quality,
            filePath = download.filePath,
            totalBytes = download.totalBytes,
            downloadedBytes = download.downloadedBytes,
            status = download.status,
            createdAt = download.createdAt,
            completedAt = download.completedAt
        )
    }

    private fun toModel(entity: DownloadEntity): DownloadItem {
        return DownloadItem(
            id = entity.id,
            animeId = entity.animeId,
            episodeNumber = entity.episodeNumber,
            title = entity.title,
            url = entity.url,
            quality = entity.quality,
            filePath = entity.filePath,
            totalBytes = entity.totalBytes,
            downloadedBytes = entity.downloadedBytes,
            status = entity.status,
            createdAt = entity.createdAt,
            completedAt = entity.completedAt
        )
    }
}