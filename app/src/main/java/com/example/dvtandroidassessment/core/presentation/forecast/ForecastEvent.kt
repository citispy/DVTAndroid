package com.example.dvtandroidassessment.core.presentation.forecast

import com.example.dvtandroidassessment.core.domain.model.AppPlace

sealed class ForecastEvent {
    data object RetryClicked : ForecastEvent()
    data object NavigationIconClicked : ForecastEvent()
    data object AddLocationClicked : ForecastEvent()

    data class DeletePlace(val place: AppPlace): ForecastEvent()
    data class PlaceClicked(val place: AppPlace) : ForecastEvent()
    data object CurrentLocationClicked : ForecastEvent()
}