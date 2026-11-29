package com.pogreb.vk_courses.domain.usecase

import com.pogreb.vk_courses.domain.entity.AppDetails
import com.pogreb.vk_courses.domain.repository.AppRepository
import kotlinx.coroutines.flow.Flow

class ObserveAppDetailsUseCase(
    private val repository: AppRepository,
) {
    operator fun invoke(id: String): Flow<AppDetails?> = repository.observeAppDetails(id)
}