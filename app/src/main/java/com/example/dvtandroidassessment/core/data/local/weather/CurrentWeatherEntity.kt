package com.example.dvtandroidassessment.core.data.local.weather

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.dvtandroidassessment.core.domain.model.CurrentWeather
import com.example.dvtandroidassessment.core.domain.model.Temperature
import com.example.dvtandroidassessment.core.domain.model.Weather
import com.example.dvtandroidassessment.core.domain.model.WeatherType

@Entity
data class CurrentWeatherEntity(
    @PrimaryKey
    val id: Int = 0,
    val currentTemp: String,
    val maxTemp: String,
    val minTemp: String,
    val weatherType: String,
)

fun CurrentWeatherEntity.toModel() = CurrentWeather(
    temperature = Temperature(currentTemp, maxTemp, minTemp),
    weather = Weather(WeatherType.fromString(weatherType))
)
