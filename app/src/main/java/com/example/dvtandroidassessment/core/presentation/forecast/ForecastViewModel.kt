package com.example.dvtandroidassessment.core.presentation.forecast

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dvtandroidassessment.core.domain.model.AppPlace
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
            ForecastEvent.RetryClicked -> getForecastForLocation(_state.value.selectedPlace)
            is ForecastEvent.DeletePlace -> deletePlace(event)
            is ForecastEvent.PlaceClicked -> onPlaceClicked(event)
            is ForecastEvent.CurrentLocationClicked -> {
                _state.updateState(selectedPlace = null)
                getForecastForLocation()
            }

            else -> Unit
        }
    }

    private fun onPlaceClicked(event: ForecastEvent.PlaceClicked) {
        with(event) {
            _state.updateState(selectedPlace = place)
            getForecastForLocation(place)
        }
    }

    private fun deletePlace(event: ForecastEvent.DeletePlace) {
        viewModelScope.launch {
            placeRepository.deletePlace(event.place)
        }
    }

    /**
     * Gets the forecast for the current location or the selected place.
     *
     * @param place The place to fetch the forecast for. If null, the current location is used.
     */
    private fun getForecastForLocation(
        place: AppPlace? = null
    ) {
        getForecastForLocationJob?.cancel()
        getForecastForLocationJob = viewModelScope.launch {
            _state.updateState(isLoading = true)

            getForecastForLocationUseCase(place).apply {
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