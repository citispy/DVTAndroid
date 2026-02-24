package com.example.dvtandroidassessment.core.domain.model

import com.example.dvtandroidassessment.core.data.local.places.PlaceEntity

data class AppPlace(
    val id: String,
    val fullText: String,
    val latitude: Double? = null,
    val longitude: Double? = null
)

fun AppPlace.toEntity() = PlaceEntity(
    id = id,
    fullText = fullText,
    latitude = latitude ?: 0.0,
    longitude = longitude ?: 0.0
)
