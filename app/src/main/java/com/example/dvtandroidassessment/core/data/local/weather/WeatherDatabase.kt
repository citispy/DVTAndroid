package com.example.dvtandroidassessment.core.data.local.weather

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.dvtandroidassessment.core.data.local.weather.WeatherTypeConverter

@Database(
    entities = [
        CurrentWeatherEntity::class,
        WeeklyForecastEntity::class
    ],
    version = 1
)
@TypeConverters(WeatherTypeConverter::class)
abstract class WeatherDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao

    companion object {
        const val DB_NAME = "weather.db"
    }
}