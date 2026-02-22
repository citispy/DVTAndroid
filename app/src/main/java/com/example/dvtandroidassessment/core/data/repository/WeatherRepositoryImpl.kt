package com.example.dvtandroidassessment.core.data.repository

import com.example.dvtandroidassessment.core.data.RemoteDataSource
import com.example.dvtandroidassessment.core.data.remote.dto.toModel
import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.map
import com.example.dvtandroidassessment.core.domain.model.CurrentWeather
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem
import com.example.dvtandroidassessment.core.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource
) : WeatherRepository {
    override suspend fun getCurrentWeather(
        latitude: Double,
        longitude: Double
    ): Result<CurrentWeather, DataError.Remote> {
        return remoteDataSource.getCurrentWeather(
            latitude = latitude,
            longitude = longitude
        ).map { response ->
            response.toModel()
        }
    }

    override suspend fun getWeeklyForecast(
        latitude: Double,
        longitude: Double
    ): Result<List<WeeklyForecastItem>, DataError.Remote> {
        return remoteDataSource.getWeeklyForecast(
            latitude = latitude,
            longitude = longitude
        ).map { response ->
            response.forecastItems?.map {
                it.toModel()
            }
                ?.groupBy { it.day }
                ?.mapNotNull { (_, readings) -> readings.maxByOrNull { it.maxTemp } }
                ?.sortedBy { it.timestamp }
                ?.subList(1, 6)
                ?: emptyList()
        }
    }
}