package com.example.dvtandroidassessment.core.presentation.forecast

import com.example.dvtandroidassessment.core.data.remote.dto.toForecastList
import com.example.dvtandroidassessment.core.data.remote.dto.toModel
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.usecase.GetForecastForLocationUseCase
import com.example.dvtandroidassessment.core.domain.usecase.GetForecastForLocationUseCaseResult
import com.example.dvtandroidassessment.currentWeather
import com.example.dvtandroidassessment.weeklyForecast
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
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
    private val testDispatcher = UnconfinedTestDispatcher()
    private val getForecastForLocationUseCase = mockk<GetForecastForLocationUseCase>()
    private lateinit var viewModel: ForecastViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = ForecastViewModel(getForecastForLocationUseCase)
    }

    @After
    fun teardown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `get forecast for location`() = runTest {
        val currentWeather = currentWeather.toModel()
        val currentWeatherResult = Result.Success(currentWeather)
        val weeklyForecast = weeklyForecast.forecastItems.toForecastList()
        val weeklyForecastResult = Result.Success(weeklyForecast)
        val getForecastForLocationUseCaseResult = GetForecastForLocationUseCaseResult(
            currentWeatherResult, weeklyForecastResult
        )
        coEvery { getForecastForLocationUseCase() } returns getForecastForLocationUseCaseResult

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
                currentWeather = currentWeather,
                weeklyForecast = weeklyForecast
            )
        )
        assertEquals(expected, results)
        job.cancel()
    }
}