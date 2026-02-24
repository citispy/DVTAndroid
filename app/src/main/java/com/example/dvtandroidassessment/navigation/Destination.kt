package com.example.dvtandroidassessment.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination: NavKey {
    @Serializable
    data object LocationPermissions: Destination
    @Serializable
    data object Home: Destination

    @Serializable
    data object PlacePicker: Destination
}