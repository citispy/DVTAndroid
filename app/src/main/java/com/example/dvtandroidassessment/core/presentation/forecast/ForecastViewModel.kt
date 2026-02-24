package com.example.dvtandroidassessment.core.presentation.forecast

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dvtandroidassessment.core.domain.onError
import com.example.dvtandroidassessment.core.domain.onSuccess
import com.example.dvtandroidassessment.core.domain.repository.PlaceRepository
import com.example.dvtandroidassessment.core.domain.usecase.GetForecastForLocationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ForecastViewModel @Inject constructor(
    private val getForecastForLocationUseCase: GetForecastForLocationUseCase,
    private val placeRepository: PlaceRepository
) : ViewModel() {
    private val _state = MutableStateFlow(ForecastUiState())
    val state = _state.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ForecastUiState()
    ).onStart {
        observeSavedPlaces()
    }

    private var getForecastForLocationJob: Job? = null

    init {
        getForecastForLocation()
    }

    fun onEvent(event: ForecastEvent) {
        when (event) {
            ForecastEvent.RetryClicked -> getForecastForLocation()
            is ForecastEvent.DeletePlace -> deletePlace(event)
            is ForecastEvent.PlaceClicked -> TODO()
            else -> Unit
        }
    }

    private fun deletePlace(event: ForecastEvent.DeletePlace) {
        viewModelScope.launch {
            placeRepository.deletePlace(event.place)
        }
    }

    private fun getForecastForLocation() {
        getForecastForLocationJob?.cancel()
        getForecastForLocationJob = viewModelScope.launch {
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

    private fun observeSavedPlaces() {
        viewModelScope.launch {
            placeRepository.getPlaces().collectLatest {
                _state.updateState(savedPlaces = it)
            }
        }
    }
}