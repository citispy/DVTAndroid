package com.example.dvtandroidassessment.core.data.repository

import com.example.dvtandroidassessment.core.data.RemoteDataSource
import com.example.dvtandroidassessment.core.data.local.weather.WeatherDao
import com.example.dvtandroidassessment.core.data.local.weather.WeeklyForecastEntity
import com.example.dvtandroidassessment.core.data.local.weather.toModel
import com.example.dvtandroidassessment.core.data.remote.dto.toForecastList
import com.example.dvtandroidassessment.core.data.remote.dto.toModel
import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.map
import com.example.dvtandroidassessment.core.domain.model.CurrentWeather
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem
import com.example.dvtandroidassessment.core.domain.model.toEntity
import com.example.dvtandroidassessment.core.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val weatherDao: WeatherDao
) : WeatherRepository {
    override suspend fun getCurrentWeather(
        latitude: Double,
        longitude: Double
    ): Result<CurrentWeather, DataError.Remote> {
        val response = remoteDataSource.getCurrentWeather(
            latitude = latitude,
            longitude = longitude
        ).map { response ->
            response.toModel()
        }

        if(response is Result.Success) {
            weatherDao.saveCurrentWeather(
                currentWeather = response.data.toEntity()
            )
            return response
        }

        val localWeather = weatherDao.getCurrentWeather()
        if(localWeather != null) {
            return Result.Success(localWeather.toModel())
        }

        return response
    }

    override suspend fun getWeeklyForecast(
        latitude: Double,
        longitude: Double
    ): Result<List<WeeklyForecastItem>, DataError.Remote> {
        val response = remoteDataSource.getWeeklyForecast(
            latitude = latitude,
            longitude = longitude
        ).map { response ->
            response.forecastItems.toForecastList()
        }

        if (response is Result.Success) {
            weatherDao.saveWeeklyForecast(
                weeklyForecast = WeeklyForecastEntity(
                    forecastItems = response.data
                )
            )
            return response
        }

        val localForecast = weatherDao.getWeeklyForecast()
        if (localForecast != null) {
            return Result.Success(localForecast.forecastItems)
        }

        return response
    }
}