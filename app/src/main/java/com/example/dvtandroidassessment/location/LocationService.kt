package com.example.dvtandroidassessment.location

import android.annotation.SuppressLint
import android.content.Context
import com.example.dvtandroidassessment.core.domain.model.UserLocation
import com.example.dvtandroidassessment.utils.roundTo2Decimal
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

interface LocationService {
    suspend fun fetchCurrentLocation(): UserLocation?
}

class LocationServiceImpl @Inject constructor(
    @param:ApplicationContext val context: Context
) : LocationService {

    @SuppressLint("MissingPermission")
    override suspend fun fetchCurrentLocation(): UserLocation? {
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

        return try {
            val result = fusedLocationClient.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                CancellationTokenSource().token
            ).await()

            UserLocation(
                latitude = result.latitude.roundTo2Decimal(),
                longitude = result.longitude.roundTo2Decimal()
            )
        } catch (e: Exception) {
            // TODO: Handle exceptions (e.g., location settings are turned off globally)
            e.printStackTrace()
            null
        }
    }
}