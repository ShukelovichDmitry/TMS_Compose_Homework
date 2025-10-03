package com.example.tms_android_homework.usecases
import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.domain.NoteRepository
import com.example.tms_android_homework.domain.usecases.GetNotesUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class GetNotesUseCaseTest {
    private val noteRepository: NoteRepository = Mockito.mock()
    private lateinit var sut: GetNotesUseCase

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
        sut = GetNotesUseCase(noteRepository)
    }

    @Test
    fun `getNotesUseCase calls getNotes All Entries`() = runTest {
        whenever(noteRepository.getNotes(false)).thenReturn(listOf(notFavoriteNote, favoriteNote))

        val res = sut.invoke(false)

        assertEquals(expected = listOf(notFavoriteNote, favoriteNote), actual = res)
        verify(noteRepository, times(1)).getNotes(false)
    }

    @Test
    fun `getNotesUseCase calls getNotes Only Favorites`() = runTest {
        whenever(noteRepository.getNotes(true)).thenReturn(listOf(favoriteNote))

        val res = sut.invoke(true)

        assertEquals(expected = listOf(favoriteNote), actual = res)
        verify(noteRepository, times(1)).getNotes(true)
    }
}