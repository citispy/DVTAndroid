package com.example.dvtandroidassessment.core.data

import com.example.dvtandroidassessment.core.data.remote.OpenWeatherApi
import com.example.dvtandroidassessment.core.data.remote.dto.CurrentWeatherDto
import com.example.dvtandroidassessment.core.data.remote.dto.WeeklyForecastDto
import com.example.dvtandroidassessment.core.data.remote.safeApiCall
import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.Result
import javax.inject.Inject

interface RemoteDataSource {
    suspend fun getCurrentWeather(
        latitude: Double,
        longitude: Double
    ): Result<CurrentWeatherDto, DataError.Remote>

    suspend fun getWeeklyForecast(
        latitude: Double,
        longitude: Double
    ): Result<WeeklyForecastDto, DataError.Remote>
}

class RemoteDataSourceImpl @Inject constructor(
    private val api: OpenWeatherApi
) : RemoteDataSource {

    override suspend fun getCurrentWeather(
        latitude: Double,
        longitude: Double
    ): Result<CurrentWeatherDto, DataError.Remote> {
        return safeApiCall {
            api.getCurrentWeather(
                latitude = latitude,
                longitude = longitude
            )
        }
    }

    override suspend fun getWeeklyForecast(
        latitude: Double,
        longitude: Double
    ): Result<WeeklyForecastDto, DataError.Remote> {
        return safeApiCall {
            api.getWeeklyForecast(
                latitude = latitude,
                longitude = longitude
            )
        }
    }
}