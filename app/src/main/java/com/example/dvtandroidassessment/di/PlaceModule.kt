package com.example.dvtandroidassessment.di

import android.content.Context
import com.example.dvtandroidassessment.core.data.local.places.PlacesDao
import com.example.dvtandroidassessment.core.data.repository.PlaceRepositoryImpl
import com.example.dvtandroidassessment.core.domain.repository.PlaceRepository
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.AutocompleteSessionToken
import com.google.android.libraries.places.api.net.PlacesClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object PlaceModule {

    @Provides
    fun provideAutoCompleteSessionToken(): AutocompleteSessionToken {
        return AutocompleteSessionToken.newInstance()
    }

    @Provides
    fun providePlacesClient(@ApplicationContext context: Context): PlacesClient {
        return Places.createClient(context)
    }

    @Provides
    fun providePlaceRepository(
        placesClient: PlacesClient,
        sessionToken: AutocompleteSessionToken,
        placeDao: PlacesDao
    ): PlaceRepository {
        return PlaceRepositoryImpl(
            placesClient = placesClient,
            sessionToken = sessionToken,
            placesDao = placeDao
        )
    }
}