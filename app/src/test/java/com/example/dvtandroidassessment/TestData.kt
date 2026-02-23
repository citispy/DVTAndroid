package com.example.dvtandroidassessment

import com.example.dvtandroidassessment.core.data.remote.dto.CurrentWeatherDto
import com.example.dvtandroidassessment.core.data.remote.dto.TemperatureDto
import com.example.dvtandroidassessment.core.data.remote.dto.WeatherDto
import com.example.dvtandroidassessment.core.data.remote.dto.WeeklyForecastDto
import com.example.dvtandroidassessment.core.data.remote.dto.WeeklyForecastItemDto

val currentWeather = CurrentWeatherDto(
    temperature = TemperatureDto(
        current = 19.0,
        max = 25.0,
        min = 18.0
    ),
    weather = listOf(
        WeatherDto(weatherType = "Clouds")
    )
)

val weeklyForecast = WeeklyForecastDto(
    forecastItems = listOf(
        WeeklyForecastItemDto(
            timestamp = 1771848000,
            temperature = TemperatureDto(
                current = 19.0,
                max = 25.0,
                min = 18.0
            ),
            weather = listOf(
                WeatherDto(weatherType = "Clouds")
            )
        ),
        WeeklyForecastItemDto(
            timestamp = 1771891200,
            temperature = TemperatureDto(
                current = 19.0,
                max = 25.0,
                min = 18.0
            ),
            weather = listOf(
                WeatherDto(weatherType = "Clouds")
            )
        ),
        WeeklyForecastItemDto(
            timestamp = 1771977600,
            temperature = TemperatureDto(
                current = 19.0,
                max = 25.0,
                min = 18.0
            ),
            weather = listOf(
                WeatherDto(weatherType = "Clouds")
            )
        ),
        WeeklyForecastItemDto(
            timestamp = 1772064000,
            temperature = TemperatureDto(
                current = 19.0,
                max = 25.0,
                min = 18.0
            ),
            weather = listOf(
                WeatherDto(weatherType = "Clouds")
            )
        ),
        WeeklyForecastItemDto(
            timestamp = 1772150400,
            temperature = TemperatureDto(
                current = 19.0,
                max = 25.0,
                min = 18.0
            ),
            weather = listOf(
                WeatherDto(weatherType = "Clouds")
            )
        ),
        WeeklyForecastItemDto(
            timestamp = 1772236800,
            temperature = TemperatureDto(
                current = 19.0,
                max = 25.0,
                min = 18.0
            ),
            weather = listOf(
                WeatherDto(weatherType = "Clouds")
            )
        ),
    )
)
const val LATITUDE = 11.0
const val LONGITUDE = 12.0