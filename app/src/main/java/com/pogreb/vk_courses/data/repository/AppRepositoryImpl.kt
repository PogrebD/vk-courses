package com.pogreb.vk_courses.data.repository

import com.pogreb.vk_courses.data.AppApi
import com.pogreb.vk_courses.data.bd.AppDetailsDao
import com.pogreb.vk_courses.data.mappers.AppDetailsMapper
import com.pogreb.vk_courses.data.mappers.AppMapper
import com.pogreb.vk_courses.data.mappers.toDomain
import com.pogreb.vk_courses.data.mappers.toEntity
import com.pogreb.vk_courses.domain.entity.App
import com.pogreb.vk_courses.domain.entity.AppDetails
import com.pogreb.vk_courses.domain.repository.AppRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AppRepositoryImpl @Inject constructor(
    private val api: AppApi,
    private val appMapper: AppMapper,
    private val appDetailsMapper: AppDetailsMapper,
    private val appDetailsDao: AppDetailsDao,
) : AppRepository {
    override suspend fun getApps(): List<App> =
        api.getApps().map { appMapper.map(it) }

    override suspend fun getAppDetails(id: String): AppDetails {
        val appDetails = appDetailsMapper.map(api.getAppDetails(id))
        appDetailsDao.insertAppDetails(appDetails.toEntity())
        return appDetails
    }

    override suspend fun loadRatingsSequentially(ids: List<String>): Map<String, Float> {
        val result = mutableMapOf<String, Float>()
        for (id in ids) {
            result[id] = api.getRating(id)
        }
        return result
    }

    override suspend fun loadRatingsInParallel(ids: List<String>): Map<String, Float> =
        coroutineScope {
            ids.map { id ->
                async { id to api.getRating(id) }
            }.awaitAll().toMap()
        }

    override fun observeAppDetails(id: String): Flow<AppDetails?> {
        return appDetailsDao.observeAppById(id).map { it?.toDomain() }
    }

    override suspend fun toggleWishlist(id: String) {
        appDetailsDao.toggleWishlist(id)
    }
}