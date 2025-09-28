package com.example.tms_android_homework.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.domain.usecases.ChangeFavoriteUseCase
import com.example.tms_android_homework.domain.usecases.GetNotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val getNotes: GetNotesUseCase,
    private val changeFavorite: ChangeFavoriteUseCase
): ViewModel() {

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, exception ->
        println("Возникло исключение в FavoriteViewModel. $exception")
    }

    private val _noteList = MutableStateFlow<List<Note>>(emptyList())
    val noteList = _noteList.asStateFlow()

    fun getFavoriteNotes() {
        viewModelScope.launch(coroutineExceptionHandler) {
            val list = getNotes.invoke(true)?: emptyList()
            _noteList.update { list }
        }
    }

    fun changeFavorite(id: String) {
        viewModelScope.launch(coroutineExceptionHandler) {
            changeFavorite.invoke(id)
            getFavoriteNotes()
        }
    }
}