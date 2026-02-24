package com.example.dvtandroidassessment.core.presentation.placepicker

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dvtandroidassessment.R
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import com.example.dvtandroidassessment.core.presentation.components.PrimaryButton
import com.example.dvtandroidassessment.ui.theme.PreviewTheme
import com.example.dvtandroidassessment.ui.theme.ThemePreviews

@Composable
fun PlacePickerScreen(
    modifier: Modifier = Modifier,
    viewModel: PlacePickerViewModel = hiltViewModel(),
    onPlaceSaved: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = state.isPlaceSaved) {
        if (state.isPlaceSaved) {
            onPlaceSaved()
        }
    }

    PlacePickerScreen(
        modifier = modifier,
        state = state,
        onEvent = {
            viewModel.onEvent(it)
        }
    )
}

@Composable
private fun PlacePickerScreen(
    modifier: Modifier = Modifier,
    state: PlacePickerUiState,
    onEvent: (PlacePickerEvent) -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(),
            value = state.searchQuery,
            placeholder = {
                Text(
                    text = stringResource(R.string.search),
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            onValueChange = {
                onEvent(PlacePickerEvent.SearchPlace(it))
            }
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(items = state.places, key = { it.id }) {
                Card(
                    modifier = Modifier
                        .animateItem()
                        .fillMaxWidth()
                        .clickable {
                            onEvent(PlacePickerEvent.PlaceClicked(it))
                        }
                ) {
                    Text(
                        modifier = Modifier.padding(16.dp),
                        text = it.fullText
                    )
                }
            }
        }
        val isEnabled by remember(state.places.size) {
            derivedStateOf { state.places.size == 1 }
        }
        PrimaryButton(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.save),
            enabled = isEnabled,
            onClick = {
                onEvent(PlacePickerEvent.SavePlace)
            }
        )
    }
}

@ThemePreviews
@Composable
fun PlacePickerScreenPreview() {
    PreviewTheme(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        val state = PlacePickerUiState(
            places = listOf(
                AppPlace(
                    id = "1",
                    fullText = "Cape Town, South Africa"
                ),
                AppPlace(
                    id = "1",
                    fullText = "Cape Coral, FL, USA"
                )
            ),
            searchQuery = "Cape"
        )

        PlacePickerScreen(
            modifier = Modifier.fillMaxSize(),
            state = state,
            onEvent = {}
        )
    }
}