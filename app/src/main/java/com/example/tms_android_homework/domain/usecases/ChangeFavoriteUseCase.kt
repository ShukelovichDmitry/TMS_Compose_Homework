package com.example.tms_android_homework.domain.usecases

import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.domain.NoteRepository
import com.example.tms_android_homework.domain.models.NoteDetailModel
import javax.inject.Inject

class ChangeFavoriteUseCase @Inject constructor(private val noteRepository: NoteRepository) {
    suspend fun invoke(id: String): Note? {
        return noteRepository.getNote(id)?.let { note ->
            val newNote = NoteDetailModel(note.title, note.description, note.imageUrl, !note.isFavorite)
            noteRepository.editNote(id, newNote)
        }
    }
}