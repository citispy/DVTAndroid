package com.example.dvtandroidassessment.core.domain.model

data class AppPlace(
    val id: String,
    val fullText: String,
    val latitude: Double? = null,
    val longitude: Double? = null
)
