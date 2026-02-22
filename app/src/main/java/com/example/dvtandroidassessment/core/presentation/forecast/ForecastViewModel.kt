package com.example.dvtandroidassessment.core.presentation.forecast

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dvtandroidassessment.core.domain.onSuccess
import com.example.dvtandroidassessment.core.domain.usecase.GetForecastForLocationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ForecastViewModel @Inject constructor(
    private val getForecastForLocationUseCase: GetForecastForLocationUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(ForecastUiState())
    val state = _state.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ForecastUiState()
    ).onStart {
        getForecastForLocation()
    }

    private suspend fun getForecastForLocation() = coroutineScope {
        _state.updateState(isLoading = true)

        getForecastForLocationUseCase().apply {
            currentWeather.onSuccess {
                _state.updateState(currentWeather = it)
            }
            weeklyForecast.onSuccess {
                _state.updateState(weeklyForecast = it)
            }
        }

        _state.updateState(isLoading = false)
    }

    fun onEvent(event: ForecastEvent) {
        when (event) {
            else -> {}
        }
    }
}