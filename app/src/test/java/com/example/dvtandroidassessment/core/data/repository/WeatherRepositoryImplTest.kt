package com.example.dvtandroidassessment.core.data.repository

import com.example.dvtandroidassessment.LATITUDE
import com.example.dvtandroidassessment.LONGITUDE
import com.example.dvtandroidassessment.core.data.RemoteDataSource
import com.example.dvtandroidassessment.core.data.local.weather.WeatherDao
import com.example.dvtandroidassessment.core.data.local.weather.WeeklyForecastEntity
import com.example.dvtandroidassessment.core.data.remote.dto.toForecastList
import com.example.dvtandroidassessment.core.data.remote.dto.toModel
import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.model.toEntity
import com.example.dvtandroidassessment.currentWeather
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
class WeatherRepositoryImplTest {
    private val dataSource = mockk<RemoteDataSource>()
    private val dao = mockk<WeatherDao>()
    private lateinit var repositoryImpl: WeatherRepositoryImpl

    @Before
    fun setup() {
        repositoryImpl = WeatherRepositoryImpl(dataSource, dao)
    }

    @Test
    fun `get current weather returns success result`() = runTest {
        coEvery { dataSource.getCurrentWeather(LATITUDE, LONGITUDE) } returns Result.Success(
            currentWeather
        )
        coEvery { dao.saveCurrentWeather(any()) } returns Unit

        val expected = Result.Success(currentWeather.toModel())
        val actual = repositoryImpl.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get current weather from local source when remote source fails`() = runTest {
        coEvery { dataSource.getCurrentWeather(LATITUDE, LONGITUDE) } returns
                Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        coEvery { dao.getCurrentWeather() } returns currentWeather.toModel().toEntity()
        val expected = Result.Success(currentWeather.toModel())
        val actual = repositoryImpl.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `return error when both remote and local sources fail for current weather`() = runTest {
        coEvery { dataSource.getCurrentWeather(LATITUDE, LONGITUDE) } returns
                Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        coEvery { dao.getCurrentWeather() } returns null
        val expected = Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        val actual = repositoryImpl.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get weekly forecast returns success result`() = runTest {
        coEvery { dataSource.getWeeklyForecast(LATITUDE, LONGITUDE) } returns Result.Success(
            weeklyForecast
        )
        coEvery { dao.saveWeeklyForecast(any()) } returns Unit
        val expected = Result.Success(weeklyForecast.forecastItems.toForecastList())
        val actual = repositoryImpl.getWeeklyForecast(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get weekly forecast from local source when remote source fails`() = runTest {
        coEvery { dataSource.getWeeklyForecast(LATITUDE, LONGITUDE) } returns Result.Error(
            DataError.Remote.REQUEST_TIMEOUT
        )
        val forecastItems = weeklyForecast.forecastItems.toForecastList()
        coEvery { dao.getWeeklyForecast() } returns WeeklyForecastEntity(
            forecastItems = forecastItems
        )
        val expected = Result.Success(forecastItems)
        val actual = repositoryImpl.getWeeklyForecast(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `return error when both remote and local sources fail for weekly forecast`() = runTest {
        coEvery { dataSource.getWeeklyForecast(LATITUDE, LONGITUDE) } returns Result.Error(
            DataError.Remote.REQUEST_TIMEOUT
        )
        coEvery { dao.getWeeklyForecast() } returns null
        val expected = Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        val actual = repositoryImpl.getWeeklyForecast(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }
}