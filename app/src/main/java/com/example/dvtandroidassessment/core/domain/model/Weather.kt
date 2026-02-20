package com.example.dvtandroidassessment.core.domain.model

data class Weather(
    val id: Int = 0,
    val main: String = "",
    val weatherType: WeatherType = WeatherType.UNKNOWN,
    val icon: String = ""
)
