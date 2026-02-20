package com.example.dvtandroidassessment.core.domain.repository

import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.model.CurrentWeather

interface WeatherRepository {
    suspend fun getCurrentWeather(
        latitude: Double,
        longitude: Double
    ): Result<CurrentWeather, DataError.Remote>
}