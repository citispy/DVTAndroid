package com.example.dvtandroidassessment.core.presentation.forecast

import com.example.dvtandroidassessment.core.data.remote.dto.toForecastList
import com.example.dvtandroidassessment.core.data.remote.dto.toModel
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import com.example.dvtandroidassessment.core.domain.repository.PlaceRepository
import com.example.dvtandroidassessment.core.domain.usecase.GetForecastForLocationUseCase
import com.example.dvtandroidassessment.core.domain.usecase.GetForecastForLocationUseCaseResult
import com.example.dvtandroidassessment.currentWeather
import com.example.dvtandroidassessment.weeklyForecast
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4


@RunWith(JUnit4::class)
@OptIn(ExperimentalCoroutinesApi::class)
class ForecastViewModelTest {
    private val getForecastForLocationUseCase = mockk<GetForecastForLocationUseCase>()

    private val placeRepository = mockk<PlaceRepository>()
    private lateinit var viewModel: ForecastViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        val currentWeatherResult = Result.Success(currentWeather.toModel())
        val weeklyForecastResult = Result.Success(weeklyForecast.forecastItems.toForecastList())
        val getForecastForLocationUseCaseResult = GetForecastForLocationUseCaseResult(
            currentWeatherResult, weeklyForecastResult
        )
        coEvery { getForecastForLocationUseCase() } returns getForecastForLocationUseCaseResult

        viewModel = ForecastViewModel(getForecastForLocationUseCase, placeRepository)
    }

    @After
    fun teardown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `get forecast for location`() = runTest {
        coEvery { placeRepository.getPlaces() } returns flowOf(emptyList())
        val results = mutableListOf<ForecastUiState>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.state.collect {
                results.add(it)
            }
        }
        val expected = listOf(
            ForecastUiState(isLoading = true),
            ForecastUiState(
                isLoading = false,
                currentWeather = currentWeather.toModel(),
                weeklyForecast = weeklyForecast.forecastItems.toForecastList()
            )
        )
        assertEquals(expected, results)
        job.cancel()
    }

    @Test
    fun `update state with saved places`() = runTest {
        val places = listOf(
            AppPlace("id1", "fullText1"),
            AppPlace("id2", "fullText2")
        )
        coEvery { placeRepository.getPlaces() } returns flowOf(places)
        val results = mutableListOf<ForecastUiState>()
        val job = launch(UnconfinedTestDispatcher()) {
            viewModel.state.collect {
                results.add(it)
            }
        }
        val expected = listOf(
            ForecastUiState(isLoading = true),
            ForecastUiState(
                isLoading = false,
                currentWeather = currentWeather.toModel(),
                weeklyForecast = weeklyForecast.forecastItems.toForecastList(),
                savedPlaces = places
            )
        )
        assertEquals(expected, results)
        job.cancel()
    }
}