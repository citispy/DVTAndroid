package com.example.dvtandroidassessment.core.presentation.forecast

sealed class ForecastEvent {
    data object RetryClicked : ForecastEvent()
    data object NavigationIconClicked : ForecastEvent()
    data object AddLocationClicked : ForecastEvent()
}