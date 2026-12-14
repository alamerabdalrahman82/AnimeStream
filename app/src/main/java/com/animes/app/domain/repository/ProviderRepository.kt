package com.animes.app.domain.repository

import com.animes.app.data.local.dao.ProviderDao
import com.animes.app.data.local.entity.ProviderEntity
import com.animes.app.domain.model.Provider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import java.util.Date

class ProviderRepository @Inject constructor(
    private val providerDao: ProviderDao
) {

    suspend fun insert(provider: Provider) {
        val entity = toEntity(provider)
        providerDao.insert(entity)
    }

    suspend fun insertAll(providers: List<Provider>) {
        val entities = providers.map { toEntity(it) }
        providerDao.insertAll(entities)
    }

    suspend fun update(provider: Provider) {
        val entity = toEntity(provider)
        providerDao.update(entity)
    }

    suspend fun delete(id: String) {
        providerDao.delete(id)
    }

    fun getActiveProviders(): Flow<List<Provider>> {
        return providerDao.getActiveProviders().map { it.map { toModel(it) } }
    }

    fun getAllProviders(): Flow<List<Provider>> {
        return providerDao.getAll().map { it.map { toModel(it) } }
    }

    suspend fun getById(id: String): Provider? {
        val entity = providerDao.getById(id)
        return entity?.let { toModel(it) }
    }

    suspend fun updateStatus(id: String, isActive: Boolean, errorMessage: String?) {
        providerDao.updateStatus(id, isActive, errorMessage, Date())
    }

    private fun toEntity(provider: Provider): ProviderEntity {
        return ProviderEntity(
            id = provider.id,
            name = provider.name,
            url = provider.url,
            type = provider.type,
            isActive = provider.isActive,
            lastChecked = provider.lastChecked,
            errorMessage = provider.errorMessage,
            supportedQualities = provider.supportedQualities
        )
    }

    private fun toModel(entity: ProviderEntity): Provider {
        return Provider(
            id = entity.id,
            name = entity.name,
            url = entity.url,
            type = entity.type,
            isActive = entity.isActive,
            lastChecked = entity.lastChecked,
            errorMessage = entity.errorMessage,
            supportedQualities = entity.supportedQualities
        )
    }
}