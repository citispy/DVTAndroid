package com.example.dvtandroidassessment.core.data.remote.dto

import com.example.dvtandroidassessment.core.domain.model.Weather
import com.example.dvtandroidassessment.core.domain.model.WeatherType
import com.google.gson.annotations.SerializedName

data class WeatherDto(
    @SerializedName("description")
    val weatherType: String? = null,
    val icon: String? = null,
    val id: Int? = null,
    val main: String? = null
)

fun WeatherDto.toModel() = Weather(
    id = id ?: 0,
    main = main ?: "",
    weatherType = WeatherType.fromString(weatherType)
)