package com.pogreb.vk_courses.di

import android.content.Context
import androidx.room.Room
import com.pogreb.vk_courses.data.bd.AppDatabase
import com.pogreb.vk_courses.data.bd.AppDetailsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
                context = context,
                klass = AppDatabase::class.java,
                name = "app_database"
            ).fallbackToDestructiveMigration(true).build()

    @Provides
    fun provideAppDao(database: AppDatabase): AppDetailsDao =
        database.appDetailsDao()
}