package com.example.dvtandroidassessment.di

import com.example.dvtandroidassessment.core.data.RemoteDataSource
import com.example.dvtandroidassessment.core.data.RemoteDataSourceImpl
import com.example.dvtandroidassessment.core.data.repository.WeatherRepositoryImpl
import com.example.dvtandroidassessment.core.domain.repository.WeatherRepository
import com.example.dvtandroidassessment.location.LocationService
import com.example.dvtandroidassessment.location.LocationServiceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {
    @Binds
    @Singleton
    abstract fun bindRemoteDataSource(
        remoteDataSourceImpl: RemoteDataSourceImpl
    ): RemoteDataSource

    @Binds
    @Singleton
    abstract fun bindWeatherRepository(
        weatherRepositoryImpl: WeatherRepositoryImpl
    ): WeatherRepository

    @Binds
    @Singleton
    abstract fun bindLocationService(
        locationServiceImpl: LocationServiceImpl
    ): LocationService

}