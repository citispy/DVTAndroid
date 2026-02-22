package com.example.dvtandroidassessment.core.presentation.forecast

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dvtandroidassessment.core.domain.onSuccess
import com.example.dvtandroidassessment.core.domain.repository.WeatherRepository
import com.example.dvtandroidassessment.location.LocationService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ForecastViewModel @Inject constructor(
    private val repository: WeatherRepository,
    private val locationService: LocationService
) : ViewModel() {
    private val _state = MutableStateFlow(ForecastUiState())
    val state = _state.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ForecastUiState()
    ).onStart {
        getCurrentWeather()
    }

    private suspend fun getCurrentWeather() = coroutineScope {
        _state.updateState(isLoading = true)

        val location = locationService.fetchCurrentLocation()
        val lat = location?.latitude ?: 0.0
        val long = location?.longitude ?: 0.0

        val currentWeatherDeferred = async {
            repository.getCurrentWeather(
                latitude = lat,
                longitude = long
            )
        }

        val weeklyForecastDeferred = async {
            repository.getWeeklyForecast(
                latitude = lat,
                longitude = long
            )
        }

        currentWeatherDeferred.await().onSuccess {
            _state.updateState(currentWeather = it)
        }
        weeklyForecastDeferred.await().onSuccess {
            _state.updateState(weeklyForecast = it)
        }

        _state.updateState(isLoading = false)
    }

    fun onEvent(event: ForecastEvent) {
        when (event) {
            else -> {}
        }
    }
}