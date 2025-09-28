package com.example.tms_android_homework.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tms_android_homework.R
import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.domain.usecases.AddNoteUseCase
import com.example.tms_android_homework.domain.usecases.ChangeFavoriteUseCase
import com.example.tms_android_homework.domain.usecases.DeleteNoteUseCase
import com.example.tms_android_homework.domain.usecases.EditNoteUseCase
import com.example.tms_android_homework.domain.usecases.GetNotesUseCase
import com.example.tms_android_homework.domain.usecases.SyncUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteViewModel @Inject constructor(
    private val addNote: AddNoteUseCase,
    private val editNote: EditNoteUseCase,
    private val deleteNote: DeleteNoteUseCase,
    private val getNotes: GetNotesUseCase,
    private val changeFavorite: ChangeFavoriteUseCase,
    private val sync: SyncUseCase
): ViewModel() {

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, exception ->
        println("Возникло исключение в NoteViewModel. $exception")
    }

    private val _noteList = MutableStateFlow<List<Note>>(emptyList())
    val noteList = _noteList.asStateFlow()

    private val _msg = MutableStateFlow(0)
    val msg = _msg.asStateFlow()

    fun getNotes(onlyFavorite: Boolean) {
        viewModelScope.launch(coroutineExceptionHandler) {
            val list = getNotes.invoke(onlyFavorite)?: emptyList()
            _noteList.emit(list)
            _msg.emit(R.string.data_is_received)
        }
    }

    fun addNote(title: String, descriptor: String, imageUrl: String) {
        viewModelScope.launch(coroutineExceptionHandler) {
            val newNote = addNote.invoke(title, descriptor, imageUrl)
            if (newNote != null) {
                _msg.emit(R.string.new_note_is_added_in_server)
            } else {
                _msg.emit(R.string.new_note_is_added_in_db)
            }
        }
    }

    fun editNote(id: String, title: String, descriptor: String,
                 imageUrl: String, isFavorite: Boolean) {
        viewModelScope.launch(coroutineExceptionHandler) {
            val updatedNote = editNote.invoke(id, title, descriptor, imageUrl, isFavorite)
            if (updatedNote != null) {
                _msg.emit(R.string.note_is_updated_in_server)
            } else {
                _msg.emit(R.string.note_is_updated_in_db)
            }
        }
    }

    fun deleteNote(id: String) {
        viewModelScope.launch(coroutineExceptionHandler) {
            if (deleteNote.invoke(id)) {
                _msg.emit(R.string.note_is_deleted_in_server)
            } else {
                _msg.emit(R.string.note_is_deleted_in_db)
            }
        }
    }

    fun sync() {
        viewModelScope.launch(coroutineExceptionHandler) {
            if (sync.invoke())
                _msg.emit(R.string.notes_synced)
            else
                _msg.emit(R.string.notes_not_synced)
        }
    }

    fun changeFavorite(id: String) {
        viewModelScope.launch(coroutineExceptionHandler) {
            if (changeFavorite.invoke(id) != null)
                _msg.emit(R.string.note_is_updated_in_server)
            else
                _msg.emit(R.string.note_is_updated_in_db)
        }
    }
}