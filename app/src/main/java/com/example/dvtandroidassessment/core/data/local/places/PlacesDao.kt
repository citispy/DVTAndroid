package com.example.dvtandroidassessment.core.data.local.places

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface PlacesDao {
    @Upsert
    suspend fun savePlace(place: PlaceEntity)

    @Query("SELECT * FROM PlaceEntity")
    fun getPlaces(): Flow<List<PlaceEntity>>

    @Delete
    suspend fun deletePlace(place: PlaceEntity)
}