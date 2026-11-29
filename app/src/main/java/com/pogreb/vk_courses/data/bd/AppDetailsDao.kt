package com.pogreb.vk_courses.data.bd

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDetailsDao {
    @Query("SELECT * FROM app_dateils_table WHERE id = :id")
    fun observeAppById(id: String): Flow<AppDetailsEntity?>

    @Query("UPDATE app_dateils_table SET isInWishlist = :isInWishlist WHERE id = :id")
    suspend fun updateWishlistStatus(id: String, isInWishlist: Boolean)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAppDetails(apps:AppDetailsEntity)

    @Query("UPDATE app_dateils_table SET isInWishlist = NOT isInWishlist WHERE id = :id")
    suspend fun toggleWishlist(id: String)
}