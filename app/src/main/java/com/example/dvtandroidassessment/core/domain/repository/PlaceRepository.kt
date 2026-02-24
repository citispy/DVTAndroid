package com.example.dvtandroidassessment.core.domain.repository

import com.example.dvtandroidassessment.core.domain.model.AppPlace
import kotlinx.coroutines.flow.Flow

interface PlaceRepository {
    suspend fun getPlaces(query: String): Flow<List<AppPlace>>
    suspend fun getPlaceDetails(place: AppPlace): Flow<AppPlace>
}