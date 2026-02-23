package com.example.dvtandroidassessment.core.data.remote.dto

import com.example.dvtandroidassessment.core.domain.model.Weather
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem
import com.example.dvtandroidassessment.utils.toDayOfTheWeek
import com.google.gson.annotations.SerializedName

data class WeeklyForecastItemDto(
    @SerializedName("dt")
    val timestamp: Long? = null,
    @SerializedName("main")
    val temperature: TemperatureDto? = null,
    val weather: List<WeatherDto>? = null
)

fun WeeklyForecastItemDto.toModel() = WeeklyForecastItem(
    timestamp = timestamp ?: 0L,
    day = timestamp?.toDayOfTheWeek().orEmpty(),
    maxTemp = temperature?.max?.toInt().toString(),
    weather = weather?.firstOrNull()?.toModel() ?: Weather()
)