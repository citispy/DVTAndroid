package com.example.dvtandroidassessment.core.domain.usecase

import com.example.dvtandroidassessment.core.data.remote.dto.toForecastList
import com.example.dvtandroidassessment.core.data.remote.dto.toModel
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.model.UserLocation
import com.example.dvtandroidassessment.core.domain.repository.WeatherRepository
import com.example.dvtandroidassessment.currentWeather
import com.example.dvtandroidassessment.location.LocationService
import com.example.dvtandroidassessment.weeklyForecast
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class GetForecastForLocationUseCaseTest {
    private val repository = mockk<WeatherRepository>()
    private val locationService = mockk<LocationService>()
    private lateinit var getForecastForLocationUseCase: GetForecastForLocationUseCase

    @Before
    fun setup() {
        getForecastForLocationUseCase = GetForecastForLocationUseCase(repository, locationService)
    }

    @Test
    fun `get forecast for location`() = runTest {
        val userLocation = UserLocation(12.0, -18.3)
        coEvery { locationService.fetchCurrentLocation() } returns userLocation
        val currentWeatherResult = Result.Success(currentWeather.toModel())
        coEvery { repository.getCurrentWeather(any(), any()) } returns
                currentWeatherResult
        val weeklyForecastResult = Result.Success(weeklyForecast.forecastItems.toForecastList())
        coEvery { repository.getWeeklyForecast(any(), any()) } returns
                weeklyForecastResult
        val expected = GetForecastForLocationUseCaseResult(
            currentWeather = currentWeatherResult,
            weeklyForecast = weeklyForecastResult
        )
        val actual = getForecastForLocationUseCase.invoke()
        assertEquals(expected, actual)
    }
}