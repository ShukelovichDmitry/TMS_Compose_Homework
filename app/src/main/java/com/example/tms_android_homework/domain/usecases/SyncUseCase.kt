package com.example.tms_android_homework.domain.usecases

import com.example.tms_android_homework.domain.NoteRepository
import javax.inject.Inject

class SyncUseCase @Inject constructor(private val noteRepository: NoteRepository) {
    suspend fun invoke(): Boolean {
        return noteRepository.sync()
    }
}