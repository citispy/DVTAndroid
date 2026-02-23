package com.example.dvtandroidassessment.core.data.remote

import com.example.dvtandroidassessment.core.data.remote.dto.CurrentWeatherDto
import com.example.dvtandroidassessment.core.data.remote.dto.WeeklyForecastDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenWeatherApi {
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
    ): Response<CurrentWeatherDto>

    @GET("forecast")
    suspend fun getWeeklyForecast(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
    ): Response<WeeklyForecastDto>
}