package com.example.dvtandroidassessment.core.presentation.placepicker

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import com.example.dvtandroidassessment.core.domain.repository.PlaceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlacePickerViewModel @Inject constructor(
    private val repository: PlaceRepository
) : ViewModel() {
    private val _state = MutableStateFlow(PlacePickerUiState())
    val state = _state.asStateFlow()

    fun onEvent(event: PlacePickerEvent) {
        when (event) {
            is PlacePickerEvent.SearchPlace -> {
                onSearchPlace(event.query)
            }

            is PlacePickerEvent.SavePlace -> {
                onSave(state.value.places.first())
            }

            is PlacePickerEvent.PlaceClicked -> {
                _state.updateState(
                    places = listOf(event.place)
                )
            }
        }
    }

    private var searchJob: Job? = null

    fun onSearchPlace(query: String) {
        _state.updateState(searchQuery = query)

        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            delay(300)
            fetchPredictions(query)
        }
    }

    private suspend fun fetchPredictions(query: String) {
        repository.getPlaces(query).collectLatest {
            _state.updateState(
                places = it
            )
        }
    }

    fun onSave(place: AppPlace) {
        viewModelScope.launch {
            repository.apply {
                val placeDetails = getPlaceDetails(place)
                savePlace(placeDetails)
            }
            _state.updateState(isPlaceSaved = true)
        }
    }
}