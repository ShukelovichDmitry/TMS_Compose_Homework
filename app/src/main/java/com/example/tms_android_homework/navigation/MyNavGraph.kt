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

@Composable
fun MyNavGraph() {
    val navController = rememberNavController()
    Scaffold(bottomBar = { MyBottomNavigationBar(navController) }) { padding ->
        NavHost(
            navController = navController,
            startDestination = "${MyNavigationRoutes.NOTES}",
            modifier = Modifier.padding(padding),
        ) {
            composable(route = "${MyNavigationRoutes.NOTES}") {
                HomeScreen(onAddBtnClicked = { navController.navigate("${MyNavigationRoutes.ADD_ITEM}") },
                    onItemClicked = { note ->
                        navController.navigate("${MyNavigationRoutes.NOTE}?title=${note.title}&" +
                                "description=${note.description}&" +
                                "imageUrl=${note.imageUrl}")
                    }
                )
            }
            composable(route = "${MyNavigationRoutes.FAVORITES}") {
                FavoritesScreen(onItemClicked = { note ->
                        navController.navigate("${MyNavigationRoutes.NOTE}?title=${note.title}&" +
                                "description=${note.description}&" +
                                "imageUrl=${note.imageUrl}")
                    }
                )
            }
            composable(
                route = "${MyNavigationRoutes.NOTE}?title={title}&description={description}&imageUrl={imageUrl}",
                arguments = listOf(
                    navArgument("title") { type = NavType.StringType },
                    navArgument("description") { type = NavType.StringType },
                    navArgument("imageUrl") { type = NavType.StringType }
                )
            ) {
                val title = it.arguments?.getString("title").orEmpty()
                val description = it.arguments?.getString("description").orEmpty()
                val imageUrl = it.arguments?.getString("imageUrl").orEmpty()
                NoteDetailScreen(title, description, imageUrl)
            }
            composable(route = "${MyNavigationRoutes.ADD_ITEM}") {
                AddItemScreen()
            }
            composable("${MyNavigationRoutes.SETTINGS}") {
                SettingScreen()
            }
        }
    }

}