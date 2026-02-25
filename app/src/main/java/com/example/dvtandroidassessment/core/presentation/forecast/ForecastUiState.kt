package com.example.dvtandroidassessment.core.presentation.forecast

import androidx.compose.runtime.Stable
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import com.example.dvtandroidassessment.core.domain.model.CurrentWeather
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

@Stable
data class ForecastUiState(
    val isLoading: Boolean = false,
    val currentWeather: CurrentWeather = CurrentWeather(),
    val weeklyForecast: List<WeeklyForecastItem> = emptyList(),
    val savedPlaces: List<AppPlace> = emptyList(),
    val selectedPlace: AppPlace? = null,
    val isError: Boolean = false
)

fun MutableStateFlow<ForecastUiState>.updateState(
    isLoading: Boolean = value.isLoading,
    currentWeather: CurrentWeather = value.currentWeather,
    weeklyForecast: List<WeeklyForecastItem> = value.weeklyForecast,
    savedPlaces: List<AppPlace> = value.savedPlaces,
    selectedPlace: AppPlace? = value.selectedPlace,
    isError: Boolean = value.isError
) {
    update {
        it.copy(
            isLoading = isLoading,
            currentWeather = currentWeather,
            weeklyForecast = weeklyForecast,
            savedPlaces = savedPlaces,
            selectedPlace = selectedPlace,
            isError = isError
        )
    }
}