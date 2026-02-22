package com.example.dvtandroidassessment.core.data.remote.dto

import com.google.gson.annotations.SerializedName

data class WeeklyForecastDto(
    @SerializedName("list")
    val forecastItems: List<WeeklyForecastItemDto>? = null,
)