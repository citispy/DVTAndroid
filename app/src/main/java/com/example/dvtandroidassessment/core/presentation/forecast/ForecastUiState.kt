package com.example.dvtandroidassessment.core.presentation.forecast

import com.example.dvtandroidassessment.core.domain.model.CurrentWeather
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

data class ForecastUiState(
    val isLoading: Boolean = true,
    val currentWeather: CurrentWeather = CurrentWeather(),
    val weeklyForecast: List<WeeklyForecastItem> = emptyList(),
)

fun MutableStateFlow<ForecastUiState>.updateState(
    isLoading: Boolean = value.isLoading,
    currentWeather: CurrentWeather = value.currentWeather,
    weeklyForecast: List<WeeklyForecastItem> = value.weeklyForecast,
) {
    update {
        it.copy(
            isLoading = isLoading,
            currentWeather = currentWeather,
            weeklyForecast = weeklyForecast,
        )
    }
}