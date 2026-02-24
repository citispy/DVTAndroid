package com.example.dvtandroidassessment.core.data.repository

import com.example.dvtandroidassessment.core.domain.model.AppPlace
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
import javax.inject.Inject

class PlaceRepositoryImpl @Inject constructor(
    private val placesClient: PlacesClient,
    private val sessionToken: AutocompleteSessionToken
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

    override suspend fun getPlaceDetails(place: AppPlace): Flow<AppPlace> {
        return flow {
            val placeDeferred: CompletableDeferred<AppPlace> = CompletableDeferred()

            placesClient.fetchPlace(
                FetchPlaceRequest.newInstance(place.id, emptyList<Place.Field>())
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
            }
            emit(placeDeferred.await())
        }
    }
}
