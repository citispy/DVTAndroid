package com.example.dvtandroidassessment.core.data.repository

import androidx.sqlite.SQLiteException
import com.example.dvtandroidassessment.core.data.local.places.PlaceEntity
import com.example.dvtandroidassessment.core.data.local.places.PlacesDao
import com.example.dvtandroidassessment.core.data.local.places.toModel
import com.example.dvtandroidassessment.core.domain.DataError
import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import com.google.android.libraries.places.api.model.AutocompleteSessionToken
import com.google.android.libraries.places.api.net.PlacesClient
import io.mockk.coEvery
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class PlaceRepositoryImplTest {

    private val placesClient = mockk<PlacesClient>()
    private val sessionToken = mockk<AutocompleteSessionToken>()
    private val placesDao = mockk<PlacesDao>()

    private lateinit var repository: PlaceRepositoryImpl

    @Before
    fun setup() {
        repository = PlaceRepositoryImpl(placesClient, sessionToken, placesDao)
    }

    @Test
    fun `savePlace successfully saves a new place`() = runTest {
        coEvery { placesDao.savePlace(any()) } returns Unit
        val expected = Result.Success(Unit)
        val actual = repository.savePlace(AppPlace("id", "fullText"))
        assertEquals(expected, actual)
    }

    @Test
    fun `savePlace handles database disk full error`() = runTest {
        coEvery { placesDao.savePlace(any()) } throws SQLiteException()
        val expected = Result.Error(DataError.Local.DISK_FULL)
        val actual = repository.savePlace(AppPlace("id", "fullText"))
        assertEquals(expected, actual)
    }


    @Test
    fun `getPlaces from database when it s empty`() = runTest {
        coEvery { placesDao.getPlaces() } returns emptyFlow()
        val actual = repository.getPlaces().toList().isEmpty()
        assertTrue(actual)
    }

    @Test
    fun `getPlaces from database returns all saved places`() = runTest {
        val places = listOf(
            PlaceEntity("id1", "fullText1", 0.0, 0.0),
            PlaceEntity("id2", "fullText2", 0.0, 0.0)
        )
        coEvery { placesDao.getPlaces() } returns flowOf(places)
        val expected = places.map { it.toModel() }
        val actual = repository.getPlaces().toList()[0]
        assertEquals(expected, actual)
    }


    @Test
    fun `deletePlace successfully deletes an existing place`() = runTest {
        coEvery { placesDao.deletePlace(any()) } returns Unit
        val expected = Result.Success(Unit)
        val actual = repository.deletePlace(AppPlace("id", "fullText"))
        assertEquals(expected, actual)
    }

    @Test
    fun `deletePlace handles database disk full error`() = runTest {
        coEvery { placesDao.deletePlace(any()) } throws SQLiteException()
        val expected = Result.Error(DataError.Local.DISK_FULL)
        val actual = repository.deletePlace(AppPlace("id", "fullText"))
        assertEquals(expected, actual)
    }
}