package com.example.tms_android_homework.repositories

import com.example.tms_android_homework.data.MockApiService
import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.data.NoteRepositoryImpl
import com.example.tms_android_homework.data.db.NoteDAO
import com.example.tms_android_homework.data.db.NoteEntity
import com.example.tms_android_homework.domain.models.NoteDetailModel
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever
import kotlin.test.assertEquals

class NoteRepositoryImplTest {
    private val apiService: MockApiService = Mockito.mock()
    private val noteDAO: NoteDAO = Mockito.mock()
    private lateinit var sut: NoteRepositoryImpl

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

    private val notFavoriteNoteEntity = NoteEntity(
        id = notFavoriteNote.id,
        title = notFavoriteNote.title,
        description = notFavoriteNote.description,
        imageUrl = notFavoriteNote.imageUrl,
        isFavorite = notFavoriteNote.isFavorite,
        isNew = false,
        isUpdated = false,
        isDeleted = false
    )

    private val favoriteNoteEntity = NoteEntity(
        id = favoriteNote.id,
        title = favoriteNote.title,
        description = favoriteNote.description,
        imageUrl = favoriteNote.imageUrl,
        isFavorite = favoriteNote.isFavorite,
        isNew = false,
        isUpdated = false,
        isDeleted = false
    )

    private val noteList = listOf(notFavoriteNote, favoriteNote)
    private val noteEntityList = listOf(notFavoriteNoteEntity, favoriteNoteEntity)

    @Before
    fun setup() {
        sut = NoteRepositoryImpl(apiService = apiService, noteDAO = noteDAO)
    }

    @Test
    fun `noteRepositoryImpl calls getNotes All Entries`() = runTest {
        whenever(apiService.fetchNotes()).thenReturn(noteList)
        whenever(noteDAO.getNotesCount()).thenReturn(0)

        val res = sut.getNotes(false)

        assertEquals(expected = listOf(notFavoriteNote), actual = res)
        verify(apiService, times(1)).fetchNotes()
        verify(noteDAO, times(1)).getAllEntities()
        verify(noteDAO, times(0)).getFavorites()
        verify(noteDAO, times(1)).insertAll(noteEntityList)
    }

    @Test
    fun `noteRepositoryImpl calls getNotes Only Favorite`() = runTest {
        whenever(apiService.fetchNotes()).thenReturn(noteList)
        whenever(noteDAO.getNotesCount()).thenReturn(0)

        val res = sut.getNotes(true)

        assertEquals(expected = listOf(favoriteNote), actual = res)

        verify(apiService, times(1)).fetchNotes()
        verify(noteDAO, times(0)).getAllEntities()
        verify(noteDAO, times(1)).getFavorites()
        verify(noteDAO, times(1)).insertAll(noteEntityList)
    }

    @Test
    fun `noteRepositoryImpl calls getNote`() = runTest {
        whenever(noteDAO.getNote(notFavoriteNote.id)).thenReturn(notFavoriteNoteEntity)

        val res = sut.getNote(notFavoriteNote.id)

        assertEquals(expected = notFavoriteNote, actual = res)

        verify(noteDAO, times(1)).getNote(notFavoriteNote.id)
    }

    @Test
    fun `noteRepositoryImpl calls addNote`() = runTest {
        val newNote = NoteDetailModel(
            title =  favoriteNote.title,
            description = favoriteNote.description,
            imageUrl = favoriteNote.imageUrl,
            isFavorite = favoriteNote.isFavorite
        )
        whenever(noteDAO.getLastId()).thenReturn(100)
        whenever(apiService.createPost(newNote)).thenReturn(favoriteNote)

        val res = sut.addNote(newNote)

        assertEquals(expected = favoriteNote, actual = res)

        verify(noteDAO, times(1)).getLastId()
        verify(apiService, times(1)).createPost(newNote)
        verify(noteDAO, times(1)).insert(favoriteNoteEntity)
    }

    @Test
    fun `noteRepositoryImpl calls editNote`() = runTest {
        val newNote = NoteDetailModel(
            title =  favoriteNote.title,
            description = favoriteNote.description,
            imageUrl = favoriteNote.imageUrl,
            isFavorite = favoriteNote.isFavorite
        )
        whenever(apiService.updateNote(favoriteNote.id, newNote)).thenReturn(favoriteNote)

        val res = sut.addNote(newNote)

        assertEquals(expected = favoriteNote, actual = res)

        verify(apiService, times(1)).updateNote(favoriteNote.id, newNote)
        verify(noteDAO, times(1)).updateEntity(favoriteNoteEntity)
    }

    @Test
    fun `noteRepositoryImpl calls deleteNote`() = runTest {
        val newNote = NoteDetailModel(
            title =  favoriteNote.title,
            description = favoriteNote.description,
            imageUrl = favoriteNote.imageUrl,
            isFavorite = favoriteNote.isFavorite
        )
        whenever(apiService.updateNote(favoriteNote.id, newNote)).thenReturn(favoriteNote)

        val res = sut.addNote(newNote)

        assertEquals(expected = favoriteNote, actual = res)

        verify(apiService, times(1)).deleteNote(favoriteNote.id)
        verify(noteDAO, times(1)).deleteEntity(favoriteNote.id)
        verify(noteDAO, times(0)).getNote(favoriteNote.id)
        verify(noteDAO, times(0)).updateEntity(NoteEntity(
            id = favoriteNote.id,
            title = favoriteNote.title,
            description = favoriteNote.description,
            imageUrl = favoriteNote.imageUrl,
            isFavorite = favoriteNote.isFavorite,
            isNew = false,
            isUpdated = false,
            isDeleted = true
        ))
    }
}