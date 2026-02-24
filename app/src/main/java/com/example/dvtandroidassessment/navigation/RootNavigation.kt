package com.example.dvtandroidassessment.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.dvtandroidassessment.core.presentation.forecast.ForecastScreen
import com.example.dvtandroidassessment.core.presentation.locationpermission.LocationPermissionScreen
import com.example.dvtandroidassessment.core.presentation.placepicker.PlacePickerScreen

@Composable
fun RootNavigation(
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(Destination.LocationPermissions)
    NavDisplay(
        backStack = backStack,
        onBack = {
            backStack.removeLastOrNull()
        },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = { key ->
            when (key) {
                is Destination.LocationPermissions -> {
                    NavEntry(key) {
                        LocationPermissionScreen(
                            modifier = Modifier
                                .safeContentPadding()
                                .fillMaxSize(),
                            onLocationPermissionGranted = {
                                backStack.clearAndAdd(Destination.Home)
                            }
                        )
                    }
                }
                is Destination.Home -> {
                    NavEntry(key) {
                        ForecastScreen(
                            modifier = Modifier
                                .fillMaxSize(),
                            onAddLocationClicked = {
                                backStack.add(Destination.PlacePicker)
                            }
                        )
                    }
                }
                is Destination.PlacePicker -> {
                    NavEntry(key) {
                        PlacePickerScreen(
                            modifier = Modifier
                                .fillMaxSize()
                                .safeContentPadding(),
                            onPlaceSaved = {
                                backStack.removeAt(backStack.lastIndex)
                            }
                        )
                    }
                }

                else -> error("Entry not found")
            }
        }
    )
}