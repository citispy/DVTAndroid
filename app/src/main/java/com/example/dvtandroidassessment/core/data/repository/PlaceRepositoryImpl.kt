package com.example.dvtandroidassessment.core.data.repository

import androidx.sqlite.SQLiteException
import com.example.dvtandroidassessment.core.data.local.places.PlacesDao
import com.example.dvtandroidassessment.core.data.local.places.toModel
import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.EmptyResult
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import com.example.dvtandroidassessment.core.domain.model.toEntity
import com.example.dvtandroidassessment.core.domain.repository.PlaceRepository
import com.google.android.libraries.places.api.model.AutocompleteSessionToken
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.net.FetchPlaceRequest
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
import com.google.android.libraries.places.api.net.PlacesClient
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PlaceRepositoryImpl @Inject constructor(
    private val placesClient: PlacesClient,
    private val sessionToken: AutocompleteSessionToken,
    private val placesDao: PlacesDao
) : PlaceRepository {
    override suspend fun getPlaces(query: String): Flow<List<AppPlace>> =
        callbackFlow {
            val request = FindAutocompletePredictionsRequest.builder()
                .setSessionToken(sessionToken)
                .setTypesFilter(listOf("(cities)"))
                .setQuery(query)
                .build()

            placesClient.findAutocompletePredictions(request)
                .addOnSuccessListener { response ->
                    trySend(
                        response.autocompletePredictions.map {
                            AppPlace(
                                id = it.placeId,
                                fullText = it.getFullText(null).toString()
                            )
                        }
                    )
                }
                .addOnFailureListener { exception ->
                    close(exception)
                }
            awaitCancellation()
        }

    override suspend fun getPlaceDetails(place: AppPlace): AppPlace {
        val placeDeferred: CompletableDeferred<AppPlace> = CompletableDeferred()

        placesClient.fetchPlace(
            FetchPlaceRequest.newInstance(
                place.id,
                listOf(Place.Field.ID, Place.Field.LOCATION)
            )
        ).addOnSuccessListener {
            val location = it.place.location
            if (location != null) {
                placeDeferred.complete(
                    place.copy(
                        latitude = location.latitude,
                        longitude = location.longitude
                    )
                )
            }
        }.addOnFailureListener {
            placeDeferred.completeExceptionally(it)
        }
        return placeDeferred.await()
    }

    override suspend fun savePlace(place: AppPlace): EmptyResult<DataError.Local> {
        return try {
            placesDao.savePlace(place.toEntity())
            Result.Success(Unit)
        } catch (e: SQLiteException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }

    override fun getPlaces(): Flow<List<AppPlace>> {
        return placesDao.getPlaces().map { placeEntities ->
            placeEntities.map {
                it.toModel()
            }
        }
    }

    override suspend fun deletePlace(place: AppPlace): EmptyResult<DataError.Local> {
        return try {
            placesDao.deletePlace(place.toEntity())
            Result.Success(Unit)
        } catch (e: SQLiteException) {
            Result.Error(DataError.Local.DISK_FULL)
        }
    }
}
