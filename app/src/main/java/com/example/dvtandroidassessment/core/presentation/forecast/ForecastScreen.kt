package com.example.dvtandroidassessment.core.presentation.forecast

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dvtandroidassessment.R
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import com.example.dvtandroidassessment.core.domain.model.CurrentWeather
import com.example.dvtandroidassessment.core.domain.model.Temperature
import com.example.dvtandroidassessment.core.domain.model.Weather
import com.example.dvtandroidassessment.core.domain.model.WeatherType
import com.example.dvtandroidassessment.core.presentation.components.PrimaryButton
import com.example.dvtandroidassessment.core.presentation.components.PrimaryIconButton
import com.example.dvtandroidassessment.core.presentation.components.PulsatingIcon
import com.example.dvtandroidassessment.core.presentation.components.RotatingIcon
import com.example.dvtandroidassessment.ui.theme.PreviewTheme
import kotlinx.coroutines.launch

@Composable
fun ForecastScreen(
    modifier: Modifier = Modifier,
    viewModel: ForecastViewModel = hiltViewModel(),
    onAddLocationClicked: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle(ForecastUiState())

    AnimatedContent(
        targetState = !state.isLoading,
        transitionSpec = {
            if (targetState) {
                (fadeIn(tween(400)) + scaleIn(
                    initialScale = 0f,
                    animationSpec = tween(400)
                )).togetherWith(fadeOut(tween(200)))
                    .using(
                        SizeTransform(clip = false) { _, _ ->
                            tween(400, easing = FastOutSlowInEasing)
                        }
                    )
            } else {
                fadeIn(tween(300)) togetherWith
                        (fadeOut(tween(300)) + scaleOut(targetScale = 0.5f))
            }
        }
    ) { targetState ->
        if (!targetState) {
            LoadingScreen(Modifier.fillMaxSize())
        } else {
            if (state.isError) {
                ErrorScreen(
                    modifier = Modifier.fillMaxSize(),
                    onEvent = {
                        viewModel.onEvent(it)
                    }
                )
            } else {
                ForecastScreen(
                    modifier = modifier,
                    state = state,
                    onEvent = {
                        when (it) {
                            ForecastEvent.AddLocationClicked -> onAddLocationClicked()

                            else -> viewModel.onEvent(it)
                        }
                    }
                )
            }
        }
    }
}


@Composable
private fun ForecastScreen(
    modifier: Modifier = Modifier,
    state: ForecastUiState,
    onEvent: (ForecastEvent) -> Unit
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            NavigationDrawerContent(
                selectedPlace = state.selectedPlace,
                savedPlaces = state.savedPlaces,
                onEvent = onEvent
            )
        }
    ) {
        ForecastScreenContent(
            modifier = modifier,
            state = state,
            onEvent = {
                when (it) {
                    ForecastEvent.NavigationIconClicked -> {
                        scope.launch {
                            drawerState.open()
                        }
                    }

                    else -> Unit
                }
            },
        )
    }
}

@Composable
private fun NavigationDrawerContent(
    modifier: Modifier = Modifier,
    selectedPlace: AppPlace?,
    savedPlaces: List<AppPlace>,
    onEvent: (ForecastEvent) -> Unit
) {
    ModalDrawerSheet(
        modifier = modifier,
        drawerContainerColor = MaterialTheme.colorScheme.secondary,
    ) {
        Spacer(Modifier.padding(32.dp))
        NavigationDrawerItem(
            modifier = Modifier.padding(horizontal = 16.dp),
            label = { Text(text = stringResource(R.string.current_location)) },
            selected = selectedPlace == null,
            onClick = {
                onEvent(ForecastEvent.CurrentLocationClicked)
            }
        )
        savedPlaces.forEach {
            NavigationDrawerItem(
                modifier = Modifier.padding(horizontal = 16.dp),
                label = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            modifier = Modifier.weight(1f),
                            text = it.fullText
                        )
                        PrimaryIconButton(
                            onClick = {
                                onEvent(ForecastEvent.DeletePlace(it))
                            },
                            painter = painterResource(R.drawable.ic_delete)
                        )
                    }
                },
                selected = selectedPlace == it,
                onClick = {
                    onEvent(ForecastEvent.PlaceClicked(it))
                }
            )
        }
        Spacer(
            modifier = Modifier.weight(1f)
        )
        PrimaryButton(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            text = stringResource(R.string.add_location),
            onClick = {
                onEvent(ForecastEvent.AddLocationClicked)
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForecastScreenContent(
    modifier: Modifier = Modifier,
    state: ForecastUiState,
    onEvent: (ForecastEvent) -> Unit
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    val text =
                        state.selectedPlace?.fullText ?: stringResource(R.string.current_location)
                    Text(
                        text = text,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                navigationIcon = {
                    PrimaryIconButton(
                        onClick = {
                            onEvent(ForecastEvent.NavigationIconClicked)
                        },
                        painter = painterResource(R.drawable.ic_menu)
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { padding ->
        val background = rememberWeatherTypeColor(state.currentWeather.weather.type)
        Column(modifier = modifier.background(background)) {
            val temp = state.currentWeather.temperature

            CurrentForecastHeader(
                modifier = Modifier.padding(padding),
                temp = temp.current,
                type = state.currentWeather.weather.type
            )
            CurrentForecastItems(
                modifier = Modifier,
                temp = temp,
            )
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(items = state.weeklyForecast) {
                    WeeklyForecastItem(
                        day = it.day,
                        weatherType = it.weather.type,
                        temp = it.maxTemp
                    )
                }
            }
        }
    }
}

@Composable
private fun CurrentForecastHeader(
    modifier: Modifier = Modifier,
    temp: String,
    type: WeatherType
) {
    Box {
        val image = rememberWeatherTypeImage(type)
        Image(
            modifier = Modifier.fillMaxWidth(),
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.FillWidth
        )
        Column(
            modifier = modifier
                .align(Alignment.TopCenter),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "$temp\u00B0",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            val text = rememberWeatherTypeText(type)
            Text(
                text = text,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun CurrentForecastItems(
    modifier: Modifier = Modifier,
    temp: Temperature,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween

    ) {
        CurrentForecastItem(
            modifier = Modifier.padding(
                horizontal = 16.dp, vertical = 8.dp
            ),
            temp = temp.min,
            type = stringResource(R.string.min)
        )

        CurrentForecastItem(
            modifier = Modifier.padding(
                horizontal = 16.dp, vertical = 8.dp
            ),
            temp = temp.current,
            type = stringResource(R.string.current)
        )

        CurrentForecastItem(
            modifier = Modifier.padding(
                horizontal = 16.dp, vertical = 8.dp
            ),
            temp = temp.max,
            type = stringResource(R.string.max)
        )
    }
}

@Composable
private fun CurrentForecastItem(
    modifier: Modifier = Modifier,
    temp: String,
    type: String
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "$temp\u00B0",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = type,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun WeeklyForecastItem(
    modifier: Modifier = Modifier,
    day: String,
    temp: String,
    weatherType: WeatherType
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            modifier = Modifier.weight(1f),
            text = day,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Start
        )

        AnimatedIcon(
            modifier = Modifier.size(32.dp),
            weatherType = weatherType
        )

        Text(
            modifier = Modifier.weight(1f),
            text = "$temp\u00B0",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun AnimatedIcon(
    modifier: Modifier = Modifier,
    weatherType: WeatherType
) {
    when (weatherType) {
        WeatherType.CLEAR, WeatherType.UNKNOWN -> {
            RotatingIcon(
                modifier = modifier,
                icon = painterResource(R.drawable.clear)
            )
        }

        WeatherType.CLOUDS -> {
            PulsatingIcon(
                modifier = modifier,
                icon = painterResource(R.drawable.partlysunny)
            )
        }

        WeatherType.RAIN -> {
            PulsatingIcon(
                modifier = modifier,
                icon = painterResource(R.drawable.rain)
            )
        }
    }
}

@Composable
fun LoadingScreen(
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            RotatingIcon(
                modifier = Modifier.size(160.dp),
                icon = painterResource(R.drawable.ic_sunny),
                tint = MaterialTheme.colorScheme.secondary,
                durationMillis = 2000
            )
            Text(
                text = stringResource(R.string.getting_forecast_for_location)
            )
        }
    }
}

@Composable
fun ErrorScreen(
    modifier: Modifier = Modifier,
    onEvent: (ForecastEvent) -> Unit
) {
    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(R.string.error_retrieving_forecast),
                color = MaterialTheme.colorScheme.error
            )
            PrimaryButton(
                text = stringResource(R.string.retry),
                onClick = {
                    onEvent(ForecastEvent.RetryClicked)
                }
            )
        }
    }
}

@Composable
private fun rememberWeatherTypeText(weatherType: WeatherType): String {
    val type by remember(weatherType) {
        mutableStateOf(weatherType)
    }
    return when (type) {
        WeatherType.CLEAR -> stringResource(R.string.sunny)
        WeatherType.CLOUDS -> stringResource(R.string.cloudy)
        WeatherType.RAIN -> stringResource(R.string.rainy)
        else -> stringResource(R.string.unknown)
    }
}

@Composable
private fun rememberWeatherTypeImage(weatherType: WeatherType): Painter {
    val type by remember(weatherType) {
        mutableStateOf(weatherType)
    }
    return when (type) {
        WeatherType.CLEAR -> painterResource(R.drawable.forest_sunny)
        WeatherType.CLOUDS -> painterResource(R.drawable.forest_cloudy)
        WeatherType.RAIN -> painterResource(R.drawable.forest_rainy)
        WeatherType.UNKNOWN -> painterResource(R.drawable.forest_sunny)
    }
}

@Composable
private fun rememberWeatherTypeColor(weatherType: WeatherType): Color {
    val type by remember(weatherType) {
        mutableStateOf(weatherType)
    }
    return when (type) {
        WeatherType.CLEAR -> MaterialTheme.colorScheme.primary
        WeatherType.CLOUDS -> MaterialTheme.colorScheme.secondary
        WeatherType.RAIN -> MaterialTheme.colorScheme.tertiary
        WeatherType.UNKNOWN -> MaterialTheme.colorScheme.primary
    }
}

@Preview(showSystemUi = true)
@Composable
fun ForecastScreenSunnyPreview() {
    PreviewTheme {
        val state = ForecastUiState(
            currentWeather = CurrentWeather(
                temperature = Temperature(
                    current = "20",
                    max = "30",
                    min = "10"
                ),
                weather = Weather(type = WeatherType.CLEAR)
            ),
            savedPlaces = listOf(
                AppPlace(
                    id = "1",
                    fullText = "Cape Town, South Africa"
                ),
                AppPlace(
                    id = "2",
                    fullText = "Pretoria, South Africa"
                )
            )
        )

        ForecastScreen(
            modifier = Modifier.fillMaxSize(),
            state = state,
            onEvent = { },
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun ForecastScreenCloudyPreview() {
    PreviewTheme {
        val state = ForecastUiState(
            currentWeather = CurrentWeather(
                temperature = Temperature(
                    current = "20",
                    max = "30",
                    min = "10"
                ),
                weather = Weather(type = WeatherType.CLOUDS)
            )
        )

        ForecastScreen(
            modifier = Modifier.fillMaxSize(),
            state = state,
            onEvent = { },
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun ForecastScreenRainyPreview() {
    PreviewTheme {
        val state = ForecastUiState(
            currentWeather = CurrentWeather(
                temperature = Temperature(
                    current = "20",
                    max = "30",
                    min = "10"
                ),
                weather = Weather(type = WeatherType.RAIN)
            )
        )

        ForecastScreen(
            modifier = Modifier.fillMaxSize(),
            state = state,
            onEvent = { },
        )
    }
}

@Preview
@Composable
private fun ErrorScreenPreview() {
    PreviewTheme {
        ErrorScreen(
            Modifier.fillMaxSize(),
            onEvent = { }
        )
    }
}

@Preview
@Composable
private fun LoadingScreenPreview() {
    PreviewTheme {
        LoadingScreen(
            Modifier.fillMaxSize()
        )
    }
}