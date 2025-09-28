package com.example.tms_android_homework.presentation.screens

import android.widget.ImageButton
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.example.tms_android_homework.data.Note
import com.bumptech.glide.integration.compose.GlideImage
import com.bumptech.glide.integration.compose.placeholder
import com.example.tms_android_homework.R

@OptIn(ExperimentalGlideComposeApi::class, ExperimentalMaterial3Api::class)
@Composable
fun NoteScreen(note: Note,
               onItemClicked: (Note) -> Unit,
               onFavoriteClicked: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth()
            .clickable { onItemClicked(note) }
    ) {
        GlideImage(
            modifier = Modifier.height(64.dp).width(64.dp),
            model = note.imageUrl,
            contentDescription = null,
            failure = placeholder(R.drawable.ic_no_img)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                modifier = Modifier.padding(10.dp),
                text = note.title,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                modifier = Modifier.padding(5.dp),
                text = note.description,
                fontSize = 14.sp
            )
        }
        if (note.isFavorite) {
            Icon(
                modifier = Modifier.clickable { onFavoriteClicked(note.id) },
                imageVector = Icons.Default.Favorite,
                contentDescription = "Not Favorite"
            )
        } else {
            Icon(
                modifier = Modifier.clickable { onFavoriteClicked(note.id) },
                imageVector = Icons.Default.FavoriteBorder,
                contentDescription = "Favorite"
            )
        }
    }
}