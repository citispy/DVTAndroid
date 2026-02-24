package com.example.dvtandroidassessment.core.data.local.weather

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem

@Entity
data class WeeklyForecastEntity(
    @PrimaryKey
    val id: Int = 0,
    val forecastItems: List<WeeklyForecastItem>
)
