package com.example.tms_android_homework.data

import com.example.tms_android_homework.domain.models.NoteDetailModel

data class Note(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val isFavorite: Boolean) {

    override fun equals(other: Any?): Boolean {
        val otherNote = other as Note
        return  this.id == otherNote.id &&
                this.title == otherNote.title &&
                this.description == otherNote.description &&
                this.imageUrl == otherNote.imageUrl &&
                this.isFavorite == otherNote.isFavorite
    }
}