package com.example.tms_android_homework.usecases

import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.domain.NoteRepository
import com.example.tms_android_homework.domain.models.NoteDetailModel
import com.example.tms_android_homework.domain.usecases.ChangeFavoriteUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class ChangeFavoriteUseCaseTest {
    private val noteRepository: NoteRepository = Mockito.mock()
    private lateinit var sut: ChangeFavoriteUseCase

    private val notFavoriteNote = Note(
        id = "100",
        title = "test not favorite title",
        description = "test not favorite description",
        imageUrl = "",
        isFavorite = false
    )

    @Before
    fun setup() {
        sut = ChangeFavoriteUseCase(noteRepository)
    }

    @Test
    fun `changeFavoriteUseCaseTest calls editNote`() = runTest {
        val expectedResult = Note(
            notFavoriteNote.id,
            notFavoriteNote.title,
            notFavoriteNote.description,
            notFavoriteNote.imageUrl,
            !notFavoriteNote.isFavorite
        )

        val updateNoteDetailModel = NoteDetailModel(
            notFavoriteNote.title,
            notFavoriteNote.description,
            notFavoriteNote.imageUrl,
            !notFavoriteNote.isFavorite
        )

        whenever(noteRepository.getNote(notFavoriteNote.id)).thenReturn(notFavoriteNote)
        whenever(noteRepository.editNote(notFavoriteNote.id, updateNoteDetailModel)).thenReturn(expectedResult)

        sut.invoke(notFavoriteNote.id)

        verify(noteRepository, times(1)).getNote(notFavoriteNote.id)
        verify(noteRepository, times(1)).editNote(notFavoriteNote.id, updateNoteDetailModel)
    }
}