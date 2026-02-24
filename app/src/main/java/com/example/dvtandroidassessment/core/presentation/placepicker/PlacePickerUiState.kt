package com.example.dvtandroidassessment.core.presentation.placepicker

import androidx.compose.runtime.Stable
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

@Stable
data class PlacePickerUiState(
    val places: List<AppPlace> = emptyList(),
    val searchQuery: String = "",
    val isPlaceSaved: Boolean = false
)

fun MutableStateFlow<PlacePickerUiState>.updateState(
    places: List<AppPlace> = value.places,
    searchQuery: String = value.searchQuery,
    isPlaceSaved: Boolean = value.isPlaceSaved
) {
    update {
        it.copy(
            places = places,
            searchQuery = searchQuery,
            isPlaceSaved = isPlaceSaved
        )
    }
}