package com.example.dvtandroidassessment.core.presentation.placepicker

import com.example.dvtandroidassessment.core.domain.Result
import com.example.dvtandroidassessment.core.domain.model.AppPlace
import com.example.dvtandroidassessment.core.domain.repository.PlaceRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(JUnit4::class)
class PlacePickerViewModelTest {
    private val repository = mockk<PlaceRepository>()
    private lateinit var viewModel: PlacePickerViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        viewModel = PlacePickerViewModel(repository)
    }

    @After
    fun teardown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `fetch places on search query entered`() = runTest {
        val places = listOf(
            AppPlace("id1", "fullText1"),
            AppPlace("id2", "fullText2")
        )
        coEvery { repository.getPlaces(any()) } returns flowOf(places)
        viewModel.onEvent(PlacePickerEvent.SearchPlace("query"))
        advanceUntilIdle()
        val actual = viewModel.state.value.places
        assertEquals(places, actual)
    }

    @Test
    fun `get place details and save place successfully`() = runTest {
        val place = AppPlace("id", "fullText")
        coEvery { repository.getPlaceDetails(any()) } returns place
        val savePlaceResult = Result.Success(Unit)
        coEvery { repository.savePlace(any()) } returns savePlaceResult
        viewModel.apply {
            onEvent(PlacePickerEvent.PlaceClicked(place))
            onEvent(PlacePickerEvent.SavePlace)
        }
        advanceUntilIdle()
        assertTrue(viewModel.state.value.isPlaceSaved)
        coVerify(exactly = 1) { repository.savePlace(place) }
    }
}