package com.example.dvtandroidassessment.core.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Weather(
    val type: WeatherType = WeatherType.UNKNOWN,
)
