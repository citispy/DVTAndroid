package com.example.dvtandroidassessment.core.data.local.weather

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface WeatherDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveCurrentWeather(
        currentWeather: CurrentWeatherEntity
    )

    @Query("SELECT * FROM CurrentWeatherEntity WHERE id = 0")
    suspend fun getCurrentWeather(): CurrentWeatherEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveWeeklyForecast(weeklyForecast: WeeklyForecastEntity)

    @Query("SELECT * FROM WeeklyForecastEntity WHERE id = 0")
    suspend fun getWeeklyForecast(): WeeklyForecastEntity?
}