package com.example.dvtandroidassessment.core.data.local

import androidx.room.TypeConverter
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem
import kotlinx.serialization.json.Json

class WeatherTypeConverter {
    @TypeConverter
    fun fromWeeklyForecastItemList(value: List<WeeklyForecastItem>): String {
        return Json.encodeToString(value)
    }

    @TypeConverter
    fun toWeeklyForecastItemList(value: String): List<WeeklyForecastItem> {
        return Json.decodeFromString(value)
    }
}