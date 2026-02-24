package com.example.dvtandroidassessment.di

import android.content.Context
import androidx.room.Room
import com.example.dvtandroidassessment.core.data.local.places.PlaceDatabase
import com.example.dvtandroidassessment.core.data.local.weather.WeatherDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    fun provideWeatherDatabase(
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

    @Provides
    fun providePlacesDatabase(
        @ApplicationContext context: Context
    ): PlaceDatabase {
        return Room.databaseBuilder(
            context,
            PlaceDatabase::class.java,
            PlaceDatabase.DB_NAME
        ).build()
    }

    @Provides
    fun providePlacesDao(database: PlaceDatabase) = database.placesDao()

}