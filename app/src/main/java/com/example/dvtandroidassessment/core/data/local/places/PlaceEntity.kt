package com.example.dvtandroidassessment.core.data.local.places

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.dvtandroidassessment.core.domain.model.AppPlace

@Entity
data class PlaceEntity(
    @PrimaryKey
    val id: String,
    val fullText: String,
    val latitude: Double,
    val longitude: Double
)

fun PlaceEntity.toModel() = AppPlace(
    id = id,
    fullText = fullText,
    latitude = latitude,
    longitude = longitude
)
