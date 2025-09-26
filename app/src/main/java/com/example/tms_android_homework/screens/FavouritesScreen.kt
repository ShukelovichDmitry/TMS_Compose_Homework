package com.example.tms_android_homework.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tms_android_homework.Item
import com.example.tms_android_homework.getTestItems

@Composable
fun FavouritesScreen(onItemClick: (Item) -> Unit) {
    val itemList: List<Item> = getTestItems()
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LazyColumn {
            items(itemList) { item ->
                Column(
                    modifier = Modifier
                        .clickable {
                            onItemClick(item)
                        }
                ) {
                    HorizontalDivider(modifier = Modifier.fillMaxWidth())
                    Text(
                        modifier = Modifier.padding(10.dp),
                        text = item.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        modifier = Modifier.padding(5.dp),
                        text = item.description,
                        fontSize = 14.sp
                    )
                    HorizontalDivider(modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(10.dp))
                }
            }
        }
    }
}