package com.example.tms_android_homework.viewmodels

import app.cash.turbine.test
import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.domain.usecases.ChangeFavoriteUseCase
import com.example.tms_android_homework.domain.usecases.GetNotesUseCase
import com.example.tms_android_homework.presentation.viewmodels.FavoriteViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class FavoriteViewModelTest {
    private val testDispatcher = StandardTestDispatcher(TestCoroutineScheduler())
    private val getNotes: GetNotesUseCase = Mockito.mock()
    private val changeFavorite: ChangeFavoriteUseCase = Mockito.mock()
    private lateinit var sut: FavoriteViewModel

    private val favoriteNote = Note(
        id = "101",
        title = "test favorite title",
        description = "test favorite description",
        imageUrl = "",
        isFavorite = true
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        sut = FavoriteViewModel(getNotes, changeFavorite)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `homeViewModel calls getAllNotes`() = runTest(testDispatcher) {
        whenever(getNotes.invoke(true)).thenReturn(listOf(favoriteNote))

        sut.getFavoriteNotes()

        testDispatcher.scheduler.advanceUntilIdle()


        sut.noteList.test {
            val res = awaitItem()
            assertEquals(expected = listOf(favoriteNote), actual = res)
            cancelAndConsumeRemainingEvents()
        }

        verify(getNotes, times(1)).invoke(true)
    }

    @Test
    fun `homeViewModel calls changeFavorite`() = runTest(testDispatcher) {
        whenever(changeFavorite.invoke(favoriteNote.id)).thenReturn(Note(
            id = favoriteNote.id,
            title = favoriteNote.title,
            description = favoriteNote.description,
            imageUrl = favoriteNote.imageUrl,
            isFavorite = false
        ))
        whenever(getNotes.invoke(true)).thenReturn(emptyList())

        sut.changeFavorite(favoriteNote.id)

        testDispatcher.scheduler.advanceUntilIdle()

        verify(changeFavorite, times(1)).invoke(favoriteNote.id)
        verify(getNotes, times(1)).invoke(true)
    }
}