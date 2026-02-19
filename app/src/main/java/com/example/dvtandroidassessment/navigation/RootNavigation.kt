package com.example.dvtandroidassessment.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.dvtandroidassessment.core.presentation.locationpermission.LocationPermissionScreen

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
                        Box(modifier = modifier) {
                            Text(
                                modifier = Modifier.align(Alignment.Center),
                                text = "Hello Android!",
                                style = MaterialTheme.typography.displayLarge
                            )
                        }
                    }
                }

                else -> error("Entry not found")
            }
        }
    )
}