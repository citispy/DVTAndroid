package com.example.dvtandroidassessment.core.presentation.placepicker

import com.example.dvtandroidassessment.core.domain.model.AppPlace

sealed class PlacePickerEvent {
    data class SearchPlace(val query: String) : PlacePickerEvent()
    data object SavePlace : PlacePickerEvent()
    data class PlaceClicked(val place: AppPlace): PlacePickerEvent()
}