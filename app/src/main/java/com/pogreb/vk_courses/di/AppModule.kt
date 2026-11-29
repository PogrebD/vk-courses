package com.pogreb.vk_courses.di

import android.app.Application
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.pogreb.vk_courses.data.AppApi
import com.pogreb.vk_courses.data.bd.AppDetailsDao
import com.pogreb.vk_courses.data.mappers.AppDetailsMapper
import com.pogreb.vk_courses.data.mappers.AppMapper
import com.pogreb.vk_courses.data.repository.AppRepositoryImpl
import com.pogreb.vk_courses.domain.repository.AppRepository
import com.pogreb.vk_courses.domain.usecase.GetAppDetailsUseCase
import com.pogreb.vk_courses.domain.usecase.GetAppsListUseCase
import com.pogreb.vk_courses.domain.usecase.LoadRatingsInParallelUseCase
import com.pogreb.vk_courses.domain.usecase.LoadRatingsSequentiallyUseCase
import com.pogreb.vk_courses.domain.usecase.ObserveAppDetailsUseCase
import com.pogreb.vk_courses.domain.usecase.ToggleWishlistUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("http://185.103.109.134")
            .addConverterFactory(Json{
                ignoreUnknownKeys = true
            }.asConverterFactory("application/json".toMediaType()))
            .build()
    }

    @Provides
    @Singleton
    fun provideSimilarAppsApi(retrofit: Retrofit): AppApi {
        return retrofit.create(AppApi::class.java)
    }

    @Provides
    @Singleton
    fun provideGetAppDetailsUseCase(repository: AppRepository): GetAppDetailsUseCase {
        return GetAppDetailsUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideGetAppListUseCase(repository: AppRepository): GetAppsListUseCase {
        return GetAppsListUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideLoadRatingsSequentiallyUseCase(repository: AppRepository): LoadRatingsSequentiallyUseCase {
        return LoadRatingsSequentiallyUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideLoadRatingsInParallelUseCase(repository: AppRepository): LoadRatingsInParallelUseCase {
        return LoadRatingsInParallelUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideObserveAppDetailsUseCase(repository: AppRepository): ObserveAppDetailsUseCase =
        ObserveAppDetailsUseCase(repository)

    @Provides
    @Singleton
    fun provideToggleWishlistUseCase(repository: AppRepository): ToggleWishlistUseCase =
        ToggleWishlistUseCase(repository)

    @Provides
    @Singleton
    fun provideAppDetailsMapper(): AppDetailsMapper {
        return AppDetailsMapper()
    }

    @Provides
    @Singleton
    fun provideAppMapper(): AppMapper {
        return AppMapper()
    }

    @Provides
    @Singleton
    fun provideAppRepository(
        api: AppApi,
        appMapper: AppMapper,
        appDetailsMapper: AppDetailsMapper,
        appDetailsDao: AppDetailsDao
    ): AppRepository {
        return AppRepositoryImpl(
            api,
            appMapper,
            appDetailsMapper,
            appDetailsDao
        )
    }
}