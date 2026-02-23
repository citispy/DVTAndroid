package com.example.dvtandroidassessment.core.data.remote.dto

import com.example.dvtandroidassessment.core.domain.model.Weather
import com.example.dvtandroidassessment.core.domain.model.WeatherType
import com.google.gson.annotations.SerializedName

data class WeatherDto(
    @SerializedName("main")
    val weatherType: String? = null
)

fun WeatherDto.toModel() = Weather(
    type = WeatherType.fromString(weatherType)
)