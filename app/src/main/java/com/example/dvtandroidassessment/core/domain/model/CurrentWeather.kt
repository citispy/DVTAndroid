package com.example.dvtandroidassessment.core.domain.model

import com.example.dvtandroidassessment.core.data.local.weather.CurrentWeatherEntity

data class CurrentWeather(
    val temperature: Temperature = Temperature(),
    val weather: Weather = Weather(),
)

// FIXME: The domain layer is not supposed to know about the data layer. Create mapper objects
fun CurrentWeather.toEntity() = CurrentWeatherEntity(
    currentTemp = temperature.current,
    maxTemp = temperature.max,
    minTemp = temperature.min,
    weatherType = weather.type.name
)
