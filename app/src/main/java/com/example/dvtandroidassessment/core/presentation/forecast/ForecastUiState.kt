package com.example.dvtandroidassessment.core.presentation.forecast

import com.example.dvtandroidassessment.core.domain.model.CurrentWeather
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

data class ForecastUiState(
    val currentWeather: CurrentWeather = CurrentWeather(),
)

fun MutableStateFlow<ForecastUiState>.updateState(
    currentWeather: CurrentWeather = value.currentWeather,
) {
    update {
        it.copy(
            currentWeather = currentWeather,
        )
    }
}