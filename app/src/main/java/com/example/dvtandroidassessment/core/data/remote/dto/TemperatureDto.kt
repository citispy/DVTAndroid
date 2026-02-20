package com.example.dvtandroidassessment.core.data.remote.dto

import com.example.dvtandroidassessment.core.domain.model.Temperature
import com.google.gson.annotations.SerializedName

data class TemperatureDto(
    val temp: Double? = null,
    @SerializedName("temp_max")
    val max: Double? = null,
    @SerializedName("temp_min")
    val min: Double? = null
)

fun TemperatureDto.toModel() = Temperature(
    temp = temp?.toInt() ?: 0,
    max = max?.toInt() ?: 0,
    min = min?.toInt() ?: 0
)