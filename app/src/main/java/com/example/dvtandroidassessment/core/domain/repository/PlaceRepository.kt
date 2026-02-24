package com.example.dvtandroidassessment.core.domain.repository

import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.EmptyResult
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import kotlinx.coroutines.flow.Flow

interface PlaceRepository {
    suspend fun getPlaces(query: String): Flow<List<AppPlace>>
    suspend fun getPlaceDetails(place: AppPlace): Flow<AppPlace>

    suspend fun savePlace(place: AppPlace): EmptyResult<DataError.Local>

    fun getPlaces(): Flow<List<AppPlace>>
    suspend fun deletePlace(place: AppPlace): EmptyResult<DataError.Local>
}