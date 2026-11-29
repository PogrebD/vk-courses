package com.pogreb.vk_courses.domain.repository

import com.pogreb.vk_courses.domain.entity.App
import com.pogreb.vk_courses.domain.entity.AppDetails
import kotlinx.coroutines.flow.Flow

interface AppRepository {
    suspend fun getApps(): List<App>
    suspend fun getAppDetails(id: String): AppDetails
    suspend fun loadRatingsSequentially(ids: List<String>): Map<String, Float>
    suspend fun loadRatingsInParallel(ids: List<String>): Map<String, Float>
    suspend fun toggleWishlist(id: String)
    fun observeAppDetails(id: String): Flow<AppDetails?>
}