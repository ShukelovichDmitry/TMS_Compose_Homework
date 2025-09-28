package com.example.tms_android_homework.presentation.screens

import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.presentation.viewmodels.FavoriteViewModel

@Composable
fun FavoritesScreen(viewModel: FavoriteViewModel = hiltViewModel(),
                    onItemClicked: (Note) -> Unit
) {
    viewModel.getFavoriteNotes()
    val noteList by viewModel.noteList.collectAsState(emptyList())

    ConstraintLayout(modifier = Modifier.fillMaxSize()) {
        val (list) = createRefs()

        LazyColumn(modifier = Modifier
            .fillMaxHeight()
            .constrainAs(list) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }) {
            items(noteList) { note ->
                NoteScreen(note, onItemClicked, viewModel::changeFavorite)
            }
        }
    }
}