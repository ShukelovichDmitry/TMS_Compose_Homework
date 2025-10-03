package com.example.tms_android_homework.viewmodels

import app.cash.turbine.test
import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.domain.usecases.ChangeFavoriteUseCase
import com.example.tms_android_homework.domain.usecases.GetNotesUseCase
import com.example.tms_android_homework.presentation.viewmodels.HomeViewModel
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
import kotlin.test.assertTrue

class HomeViewModelTest {
    private val testDispatcher = StandardTestDispatcher(TestCoroutineScheduler())
    private val getNotes: GetNotesUseCase = Mockito.mock()
    private val changeFavorite: ChangeFavoriteUseCase = Mockito.mock()
    private lateinit var sut: HomeViewModel

    private val notFavoriteNote = Note(
        id = "100",
        title = "test not favorite title",
        description = "test not favorite description",
        imageUrl = "",
        isFavorite = false
    )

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
        sut = HomeViewModel(getNotes, changeFavorite)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `homeViewModel calls getAllNotes`() = runTest(testDispatcher) {
        whenever(getNotes.invoke(false)).thenReturn(listOf(notFavoriteNote, favoriteNote))

        sut.getAllNotes()

        testDispatcher.scheduler.advanceUntilIdle()

        sut.noteList.test {
            val res = awaitItem()
            assertEquals(expected = listOf(notFavoriteNote, favoriteNote), actual = res)
            cancelAndConsumeRemainingEvents()
        }

        verify(getNotes, times(1)).invoke(false)
    }

    @Test
    fun `homeViewModel calls changeFavorite`() = runTest(testDispatcher) {
        val updatedNote = Note(
            id = notFavoriteNote.id,
            title = notFavoriteNote.title,
            description = notFavoriteNote.description,
            imageUrl = notFavoriteNote.imageUrl,
            isFavorite = true
        )

        whenever(changeFavorite.invoke(notFavoriteNote.id)).thenReturn(updatedNote)
        whenever(getNotes.invoke(false)).thenReturn(listOf(updatedNote, favoriteNote))

        sut.changeFavorite(notFavoriteNote.id)

        testDispatcher.scheduler.advanceUntilIdle()

        verify(changeFavorite, times(1)).invoke(notFavoriteNote.id)
        verify(getNotes, times(1)).invoke(false)
    }
}