package com.example.dvtandroidassessment.core.data

import com.example.dvtandroidassessment.LATITUDE
import com.example.dvtandroidassessment.LONGITUDE
import com.example.dvtandroidassessment.core.data.remote.OpenWeatherApi
import com.example.dvtandroidassessment.core.data.remote.dto.CurrentWeatherDto
import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.currentWeather
import com.example.dvtandroidassessment.weeklyForecast
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import retrofit2.Response
import java.net.SocketTimeoutException
import java.nio.channels.UnresolvedAddressException

@RunWith(JUnit4::class)
class RemoteDataSourceImplTest {

    private val api = mockk<OpenWeatherApi>()
    private lateinit var dataSource: RemoteDataSourceImpl

    @Before
    fun setup() {
        dataSource = RemoteDataSourceImpl(api)
    }

    @Test
    fun `get current weather returns success result`() = runTest {
        coEvery { api.getCurrentWeather(LATITUDE, LONGITUDE) } returns Response.success(
            currentWeather
        )

        val expected = Result.Success(currentWeather)
        val actual = dataSource.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get weekly forecast returns success result`() = runTest {
        coEvery { api.getWeeklyForecast(LATITUDE, LONGITUDE) } returns Response.success(
            weeklyForecast
        )
        val expected = Result.Success(weeklyForecast)
        val actual = dataSource.getWeeklyForecast(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    // FIXME: The following tests should probably go into an ApiHelpersTest but adding them here for simplicity

    @Test
    fun `get current weather returns timeout result`() = runTest {
        coEvery {
            api.getCurrentWeather(
                LATITUDE, LONGITUDE
            )
        } throws SocketTimeoutException()

        val expected = Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        val actual = dataSource.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get current weather returns no internet result`() = runTest {
        coEvery {
            api.getCurrentWeather(
                LATITUDE, LONGITUDE
            )
        } throws UnresolvedAddressException()

        val expected = Result.Error(DataError.Remote.NO_INTERNET)
        val actual = dataSource.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get current weather returns unknown result`() = runTest {
        coEvery { api.getCurrentWeather(LATITUDE, LONGITUDE) } throws Exception()

        val expected = Result.Error(DataError.Remote.UNKNOWN)
        val actual = dataSource.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get current weather returns timeout on error response`() = runTest {
        coEvery { api.getCurrentWeather(LATITUDE, LONGITUDE) } returns
                Response.error<CurrentWeatherDto>(408, ResponseBody.EMPTY)

        val expected = Result.Error(DataError.Remote.REQUEST_TIMEOUT)
        val actual = dataSource.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get current weather returns too many requests on 429 error response`() = runTest {
        coEvery { api.getCurrentWeather(LATITUDE, LONGITUDE) } returns
                Response.error<CurrentWeatherDto>(429, ResponseBody.EMPTY)

        val expected = Result.Error(DataError.Remote.TOO_MANY_REQUESTS)
        val actual = dataSource.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get current weather returns server on 500 error response`() = runTest {
        coEvery { api.getCurrentWeather(LATITUDE, LONGITUDE) } returns
                Response.error<CurrentWeatherDto>(500, ResponseBody.EMPTY)

        val expected = Result.Error(DataError.Remote.SERVER)
        val actual = dataSource.getCurrentWeather(LATITUDE, LONGITUDE)
        assertEquals(expected, actual)
    }

    @Test
    fun `get current weather returns unknown error on error responses under 408 over 599`() =
        runTest {
            coEvery { api.getCurrentWeather(LATITUDE, LONGITUDE) } returns
                    Response.error<CurrentWeatherDto>(600, ResponseBody.EMPTY)

            val expected = Result.Error(DataError.Remote.UNKNOWN)
            val actual = dataSource.getCurrentWeather(LATITUDE, LONGITUDE)
            assertEquals(expected, actual)
        }
}