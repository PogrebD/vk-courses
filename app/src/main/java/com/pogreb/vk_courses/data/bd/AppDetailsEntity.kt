package com.pogreb.vk_courses.data.bd

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.pogreb.vk_courses.domain.entity.Category

@Entity(tableName = "app_dateils_table")
data class AppDetailsEntity(

    @PrimaryKey
    val id: String,
    val name: String,
    val developer: String,
    val category: Category,
    val ageRating: Int,
    val size: Float,
    val iconUrl: String,
    val screenshotUrlList: List<String>?,
    val description: String,
    val isInWishlist: Boolean = false,
)
