package com.example.tms_android_homework.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.tms_android_homework.data.Note

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = false) val id: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val isFavorite: Boolean,
    //Запись создана в БД, но не сохранена на сервере
    var isNew: Boolean,
    //Запись обновлена в БД, но не сохранена на сервере
    var isUpdated: Boolean,
    //Запись удалена из БД, но не удалена с сервера
    var isDeleted: Boolean
) {

    override fun equals(other: Any?): Boolean {
        val otherNote = other as NoteEntity
        return  this.id == otherNote.id &&
                this.title == otherNote.title &&
                this.description == otherNote.description &&
                this.imageUrl == otherNote.imageUrl &&
                this.isFavorite == otherNote.isFavorite &&
                this.isNew == otherNote.isNew &&
                this.isUpdated == otherNote.isUpdated &&
                this.isDeleted == otherNote.isDeleted
    }
}