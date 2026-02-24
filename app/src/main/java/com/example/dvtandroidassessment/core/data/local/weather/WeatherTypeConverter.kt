package com.example.dvtandroidassessment.core.data.local.weather

import androidx.room.TypeConverter
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem
import kotlinx.serialization.json.Json

class WeatherTypeConverter {
    @TypeConverter
    fun fromWeeklyForecastItemList(value: List<WeeklyForecastItem>): String {
        return Json.Default.encodeToString(value)
    }

    @TypeConverter
    fun toWeeklyForecastItemList(value: String): List<WeeklyForecastItem> {
        return Json.Default.decodeFromString(value)
    }
}