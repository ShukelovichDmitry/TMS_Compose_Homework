package com.example.tms_android_homework.domain.usecases

import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.domain.NoteRepository
import javax.inject.Inject

class GetNotesUseCase @Inject constructor(private val noteRepository: NoteRepository) {
    suspend fun invoke(onlyFavorite: Boolean): List<Note>? {
        return noteRepository.getNotes(onlyFavorite)
    }
}