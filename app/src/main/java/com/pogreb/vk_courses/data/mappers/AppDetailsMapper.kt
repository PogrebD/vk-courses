package com.pogreb.vk_courses.data.mappers

import com.pogreb.vk_courses.data.bd.AppDetailsEntity
import com.pogreb.vk_courses.data.dto.AppDetailsDto
import com.pogreb.vk_courses.domain.entity.AppDetails

class AppDetailsMapper {
    fun map(dto: AppDetailsDto): AppDetails =
        AppDetails(
            id = dto.id,
            name = dto.name,
            developer = dto.developer,
            category = dto.category,
            ageRating = dto.ageRating,
            size = dto.size,
            iconUrl = dto.iconUrl,
            screenshotUrlList = dto.screenshots,
            description = dto.description
        )
}

fun AppDetailsEntity.toDomain(): AppDetails {
    return AppDetails(
        id = id,
        name = name,
        developer = developer,
        category = category,
        ageRating = ageRating,
        size = size,
        iconUrl = iconUrl,
        screenshotUrlList = screenshotUrlList,
        description = description,
        isInWishlist = isInWishlist
    )
}

fun AppDetails.toEntity(): AppDetailsEntity {
    return AppDetailsEntity(
        id = id,
        name = name,
        developer = developer,
        category = category,
        ageRating = ageRating,
        size = size,
        iconUrl = iconUrl,
        screenshotUrlList = screenshotUrlList,
        description = description,
        isInWishlist = isInWishlist
    )
}