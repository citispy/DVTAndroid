package com.example.dvtandroidassessment.core.data.remote.dto

import com.example.dvtandroidassessment.core.domain.model.CurrentWeather
import com.example.dvtandroidassessment.core.domain.model.Temperature
import com.example.dvtandroidassessment.core.domain.model.Weather
import com.google.gson.annotations.SerializedName

data class CurrentWeatherDto(
    @SerializedName("main")
    val temperature: TemperatureDto? = null,
    val weather: List<WeatherDto>? = null,
)

fun CurrentWeatherDto.toModel() = CurrentWeather(
    temperature = temperature?.toModel() ?: Temperature(),
    weather = weather?.firstOrNull()?.toModel() ?: Weather()
)