package com.example.dvtandroidassessment.core.presentation.forecast

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dvtandroidassessment.core.domain.onSuccess
import com.example.dvtandroidassessment.core.domain.repository.WeatherRepository
import com.example.dvtandroidassessment.location.LocationService
import dagger.hilt.android.lifecycle.HiltViewModel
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

    private suspend fun getCurrentWeather() {
        val location = locationService.fetchCurrentLocation()

        repository.getCurrentWeather(
            latitude = location?.latitude ?: 0.0,
            longitude = location?.longitude ?: 0.0
        ).onSuccess {
            _state.updateState(currentWeather = it)
        }
    }

    fun onEvent(event: ForecastEvent) {
        when (event) {
            else -> {}
        }
    }
}