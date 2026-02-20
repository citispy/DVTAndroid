package com.example.dvtandroidassessment.core.domain.model

enum class WeatherType {
    CLEAR, CLOUDS, RAIN, UNKNOWN;

    companion object {
        fun fromString(value: String?): WeatherType {
            val type = value?.uppercase() ?: return UNKNOWN
            return try {
                WeatherType.valueOf(type)
            } catch (e: Exception) {
                UNKNOWN
            }
        }
    }
}