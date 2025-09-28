package com.example.tms_android_homework.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tms_android_homework.presentation.NoteViewModel
import com.example.tms_android_homework.presentation.screens.HomeScreen
import com.example.tms_android_homework.presentation.screens.NoteDetailScreen
import com.example.tms_android_homework.presentation.screens.SettingScreen

@Composable
fun MyNavGraph() {
    val navController = rememberNavController()
    Scaffold(bottomBar = { MyBottomNavigationBar(navController) }) { padding ->
        val viewModel: NoteViewModel = hiltViewModel()
        NavHost(
            navController = navController,
            startDestination = "${MyNavigationRoutes.NOTES}/false",
            modifier = Modifier.padding(padding),
        ) {
            composable(
                route = "${MyNavigationRoutes.NOTES}/{onlyFavorite}",
                arguments = listOf(navArgument("onlyFavorite") { type = NavType.BoolType })
            ) {
                val onlyFavorite = it.arguments?.getBoolean("onlyFavorite")!!
                viewModel.getNotes(onlyFavorite)
                val noteList by viewModel.noteList.collectAsState()
                HomeScreen(
                    onAddBtnClicked = { navController.navigate("${MyNavigationRoutes.ADD_ITEM}") },
                    onItemClicked = { note ->
                        navController.navigate("${MyNavigationRoutes.NOTE}?title=${note.title}&" +
                                "description=${note.description}&" +
                                "imageUrl=${note.imageUrl}")
                    },
                    onFavoriteClicked = { id ->
                        viewModel.changeFavorite(id)
                        navController.navigate("${MyNavigationRoutes.NOTES}/$onlyFavorite")
                    },
                    noteList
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
            composable("${MyNavigationRoutes.SETTINGS}") {
                SettingScreen()
            }
        }
    }

}