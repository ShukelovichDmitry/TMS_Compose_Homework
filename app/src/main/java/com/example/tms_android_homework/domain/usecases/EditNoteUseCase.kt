package com.example.tms_android_homework.domain.usecases

import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.domain.NoteRepository
import com.example.tms_android_homework.domain.models.NoteDetailModel
import javax.inject.Inject

class EditNoteUseCase @Inject constructor(private val noteRepository: NoteRepository) {
    suspend fun invoke(id: String, title: String, description: String,
                       imageUrl: String, isFavorite: Boolean): Note? {
        val newNote = NoteDetailModel(title, description, imageUrl, isFavorite)
        return noteRepository.editNote(id, newNote)
    }
}