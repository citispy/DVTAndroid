package com.example.dvtandroidassessment.core.presentation.forecast

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dvtandroidassessment.core.domain.onError
import com.example.dvtandroidassessment.core.domain.onSuccess
import com.example.dvtandroidassessment.core.domain.usecase.GetForecastForLocationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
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

    private var getForecastForLocationJob: Job? = null
    fun onEvent(event: ForecastEvent) {
        when (event) {
            ForecastEvent.RetryClicked -> {
                getForecastForLocationJob?.cancel()
                getForecastForLocationJob = viewModelScope.launch {
                    getForecastForLocation()
                }
            }

            else -> Unit
        }
    }

    private suspend fun getForecastForLocation() = coroutineScope {
        _state.updateState(isLoading = true)

        getForecastForLocationUseCase().apply {
            currentWeather
                .onSuccess {
                    _state.updateState(
                        isError = false,
                        currentWeather = it
                    )
                }
                .onError {
                    _state.updateState(isError = true)
                }

            weeklyForecast
                .onSuccess {
                    _state.updateState(
                        isError = false,
                        weeklyForecast = it
                    )
                }
                .onError {
                    _state.updateState(isError = true)
                }
        }

        _state.updateState(isLoading = false)
    }
}