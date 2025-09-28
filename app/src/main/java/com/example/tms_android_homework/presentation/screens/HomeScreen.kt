package com.example.tms_android_homework.presentation.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.tms_android_homework.R
import com.example.tms_android_homework.data.Note
import com.example.tms_android_homework.presentation.viewmodels.HomeViewModel

@Composable
fun HomeScreen(viewModel: HomeViewModel = hiltViewModel(),
               onAddBtnClicked: () -> Unit,
               onItemClicked: (Note) -> Unit
) {
    viewModel.getAllNotes()
    val noteList by viewModel.noteList.collectAsState(emptyList())

    ConstraintLayout(modifier = Modifier.fillMaxSize()) {

        val (list, button) = createRefs()

        LazyColumn(modifier = Modifier
            .constrainAs(list) {
            top.linkTo(parent.top)
            start.linkTo(parent.start)
            bottom.linkTo(button.top)
        }) {
            items(noteList) { note ->
                NoteScreen(note, onItemClicked, viewModel::changeFavorite)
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