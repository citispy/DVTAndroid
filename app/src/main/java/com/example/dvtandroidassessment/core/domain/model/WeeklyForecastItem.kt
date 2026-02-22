package com.example.dvtandroidassessment.core.domain.model

data class WeeklyForecastItem(
    val timestamp: Long,
    val day: String,
    val maxTemp: String,
    val weather: Weather
)
