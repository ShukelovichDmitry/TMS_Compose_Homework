package com.example.tms_android_homework.presentation.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.tms_android_homework.R
import com.example.tms_android_homework.data.Note

@Composable
fun HomeScreen(onAddBtnClicked: () -> Unit,
               onItemClicked: (Note) -> Unit,
               onFavoriteClicked: (String) -> Unit,
               noteList: List<Note>) {

    ConstraintLayout(modifier = Modifier.fillMaxSize()) {
        val (list, button) = createRefs()

        LazyColumn(modifier = Modifier
            .constrainAs(list) {
            top.linkTo(parent.top)
            start.linkTo(parent.start)
        }) {
            items(noteList) { note ->
                NoteScreen(note, onItemClicked, onFavoriteClicked)
            }
        }

        FloatingActionButton(
            onClick = onAddBtnClicked,
            modifier = Modifier.constrainAs(button) {
                end.linkTo(parent.end)
                bottom.linkTo(parent.bottom)
            }
        ) {
            Icon(Icons.Filled.Add, stringResource(R.string.add_note_btn_text))
        }
    }
}