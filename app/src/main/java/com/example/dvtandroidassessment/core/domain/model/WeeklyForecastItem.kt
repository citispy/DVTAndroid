package com.example.dvtandroidassessment.core.domain.model

import kotlinx.serialization.Serializable

// Strictly speaking, this shouldn't be serializable in clean architecture
@Serializable
data class WeeklyForecastItem(
    val timestamp: Long,
    val day: String,
    val maxTemp: String,
    val weather: Weather
)
