package com.example.tms_android_homework.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tms_android_homework.presentation.screens.AddItemScreen
import com.example.tms_android_homework.presentation.screens.FavoritesScreen
import com.example.tms_android_homework.presentation.screens.HomeScreen
import com.example.tms_android_homework.presentation.screens.NoteDetailScreen
import com.example.tms_android_homework.presentation.screens.SettingScreen

const val NOTES = "notes"
const val FAVORITES = "favorites"
const val NOTE = "note"
const val ADD_ITEM ="add_item"
const val SETTINGS = "settings"

const val TITLE = "title"
const val DESCRIPTION = "description"
const val IMAGE_URL = "imageUrl"

@Composable
fun MyNavGraph() {
    val navController = rememberNavController()
    Scaffold(bottomBar = { MyBottomNavigationBar(navController) }) { padding ->
        NavHost(
            navController = navController,
            startDestination = NOTES,
            modifier = Modifier.padding(padding),
        ) {
            composable(NOTES) {
                HomeScreen(onAddBtnClicked = { navController.navigate(ADD_ITEM) },
                    onItemClicked = { note ->
                        navController.navigate("$NOTE?" +
                                "$TITLE=${note.title}&" +
                                "$DESCRIPTION=${note.description}&" +
                                "$IMAGE_URL=${note.imageUrl}")
                    }
                )
            }
            composable(FAVORITES) {
                FavoritesScreen(onItemClicked = { note ->
                        navController.navigate("$NOTE?" +
                                "$TITLE=${note.title}&" +
                                "$DESCRIPTION=${note.description}&" +
                                "$IMAGE_URL=${note.imageUrl}")
                    }
                )
            }
            composable(
                route = "$NOTE?" +
                        "$TITLE={$TITLE}&" +
                        "$DESCRIPTION={$DESCRIPTION}&" +
                        "$IMAGE_URL={$IMAGE_URL}",
                arguments = listOf(
                    navArgument(TITLE) { type = NavType.StringType },
                    navArgument(DESCRIPTION) { type = NavType.StringType },
                    navArgument(IMAGE_URL) { type = NavType.StringType }
                )
            ) {
                val title = it.arguments?.getString(TITLE).orEmpty()
                val description = it.arguments?.getString(DESCRIPTION).orEmpty()
                val imageUrl = it.arguments?.getString(IMAGE_URL).orEmpty()
                NoteDetailScreen(title, description, imageUrl)
            }
            composable(ADD_ITEM) {
                AddItemScreen()
            }
            composable(SETTINGS) {
                SettingScreen()
            }
        }
    }

}