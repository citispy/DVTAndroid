package com.example.dvtandroidassessment.core.domain.usecase

import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.model.AppLocation
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import com.example.dvtandroidassessment.core.domain.model.CurrentWeather
import com.example.dvtandroidassessment.core.domain.model.WeeklyForecastItem
import com.example.dvtandroidassessment.core.domain.repository.WeatherRepository
import com.example.dvtandroidassessment.location.LocationService
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import javax.inject.Inject

class GetForecastForLocationUseCase @Inject constructor(
    private val repository: WeatherRepository,
    private val locationService: LocationService
) {
    suspend operator fun invoke(place: AppPlace? = null): GetForecastForLocationUseCaseResult = coroutineScope {
        val location = place?.run {
            AppLocation(latitude ?: 0.0, longitude ?: 0.0)
        } ?: locationService.fetchCurrentLocation()

        val lat = location?.latitude ?: 0.0
        val long = location?.longitude ?: 0.0

        // Use async for parallel execution
        val currentWeatherDeferred = async {
            repository.getCurrentWeather(
                latitude = lat,
                longitude = long
            )
        }

        val weeklyForecastDeferred = async {
            repository.getWeeklyForecast(
                latitude = lat,
                longitude = long
            )
        }

        GetForecastForLocationUseCaseResult(
            currentWeatherDeferred.await(),
            weeklyForecastDeferred.await()
        )
    }
}

data class GetForecastForLocationUseCaseResult(
    val currentWeather: Result<CurrentWeather, DataError.Remote>,
    val weeklyForecast: Result<List<WeeklyForecastItem>, DataError.Remote>
)