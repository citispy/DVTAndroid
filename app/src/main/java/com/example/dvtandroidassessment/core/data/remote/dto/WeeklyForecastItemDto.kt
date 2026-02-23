package com.example.dvtandroidassessment.core.data.remote.dto

import com.example.dvtandroidassessment.core.domain.model.Weather
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem
import com.example.dvtandroidassessment.utils.toDayOfTheWeek
import com.google.gson.annotations.SerializedName

data class WeeklyForecastItemDto(
    @SerializedName("dt")
    val timestamp: Long? = null,
    @SerializedName("main")
    val temperature: TemperatureDto? = null,
    val weather: List<WeatherDto>? = null
)

fun WeeklyForecastItemDto.toModel() = WeeklyForecastItem(
    timestamp = timestamp ?: 0L,
    day = timestamp?.toDayOfTheWeek().orEmpty(),
    maxTemp = temperature?.max?.toInt().toString(),
    weather = weather?.firstOrNull()?.toModel() ?: Weather()
)

/**
 * Converts a list of [WeeklyForecastItemDto] to a list of [WeeklyForecastItem]
 *
 * Filters the list of [WeeklyForecastItemDto] and removes duplicate days by only inserting the
 * highest temperature for a specific day
 * Also removes the first item in the list as it is the current day's forecast
 */
fun List<WeeklyForecastItemDto>?.toForecastList(): List<WeeklyForecastItem> {
    return this?.map {
        it.toModel()
    }
        ?.groupBy { it.day }
        ?.mapNotNull { (_, readings) -> readings.maxByOrNull { it.maxTemp } }
        ?.sortedBy { it.timestamp }
        ?.subList(1, 6)
        ?: emptyList()
}