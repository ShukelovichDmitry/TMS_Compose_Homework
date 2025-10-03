package com.example.tms_android_homework.domain.models

class NoteDetailModel(
    val title: String,
    val description: String,
    val imageUrl: String,
    val isFavorite: Boolean
) {
    override fun equals(other: Any?): Boolean {
        val otherNote = other as NoteDetailModel
        return  this.title == otherNote.title &&
                this.description == otherNote.description &&
                this.imageUrl == otherNote.imageUrl &&
                this.isFavorite == otherNote.isFavorite
    }
}