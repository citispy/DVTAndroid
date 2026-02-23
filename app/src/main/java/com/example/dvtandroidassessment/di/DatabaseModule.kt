package com.example.dvtandroidassessment.di

import android.content.Context
import androidx.room.Room
import com.example.dvtandroidassessment.core.data.local.WeatherDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    fun provideDatabase(
        @ApplicationContext context: Context
    ): WeatherDatabase {
        return Room.databaseBuilder(
            context,
            WeatherDatabase::class.java,
            WeatherDatabase.DB_NAME
        ).build()
    }

    @Provides
    fun provideWeatherDao(database: WeatherDatabase) = database.weatherDao()
}