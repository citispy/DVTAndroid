package com.example.dvtandroidassessment.core.domain.model

data class CurrentWeather(
    val temperature: Temperature = Temperature(),
    val weather: List<Weather> = emptyList(),
)
