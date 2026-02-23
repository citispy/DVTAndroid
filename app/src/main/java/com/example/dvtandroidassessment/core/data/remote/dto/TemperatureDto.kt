package com.example.dvtandroidassessment.core.data.remote.dto

import com.example.dvtandroidassessment.core.domain.model.Temperature
import com.google.gson.annotations.SerializedName

data class TemperatureDto(
    @SerializedName("temp")
    val current: Double? = null,
    @SerializedName("temp_max")
    val max: Double? = null,
    @SerializedName("temp_min")
    val min: Double? = null
)

fun TemperatureDto.toModel() = Temperature(
    current = current?.toInt()?.toString().orEmpty(),
    max = max?.toInt()?.toString().orEmpty(),
    min = min?.toInt()?.toString().orEmpty()
)