package com.example.dvtandroidassessment.core.data.repository

import com.example.dvtandroidassessment.core.data.RemoteDataSource
import com.example.dvtandroidassessment.core.data.remote.dto.CurrentWeatherDto
import com.example.dvtandroidassessment.core.data.remote.dto.TemperatureDto
import com.example.dvtandroidassessment.core.data.remote.dto.WeatherDto
import com.example.dvtandroidassessment.core.data.remote.dto.toModel
import com.example.dvtandroidassessment.core.domain.Result
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class WeatherRepositoryImplTest {
    private val dataSource = mockk<RemoteDataSource>()
    private lateinit var repositoryImpl: WeatherRepositoryImpl

    @Before
    fun setup() {
        repositoryImpl = WeatherRepositoryImpl(dataSource)
    }

    @Test
    fun `get current weather returns success result`() = runTest {
        val currentWeather = CurrentWeatherDto(
            temperature = TemperatureDto(
                current = 19.0,
                max = 25.0,
                min = 18.0
            ),
            weather = listOf(
                WeatherDto(weatherType = "Clouds")
            )
        )
        val latitude = 11.0
        val longitude = 12.0

        coEvery { dataSource.getCurrentWeather(latitude, longitude) } returns Result.Success(currentWeather)

        val expected = Result.Success(currentWeather.toModel())
        val actual = repositoryImpl.getCurrentWeather(latitude, longitude)
        assertEquals(expected, actual)
    }
}