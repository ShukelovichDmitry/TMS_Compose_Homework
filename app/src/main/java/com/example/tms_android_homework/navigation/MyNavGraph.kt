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
import com.example.tms_android_homework.screens.AddItemScreen
import com.example.tms_android_homework.screens.FavouriteDetailScreen
import com.example.tms_android_homework.screens.FavouritesScreen
import com.example.tms_android_homework.screens.HomeScreen
import com.example.tms_android_homework.screens.SettingScreen

@Composable
fun MyNavGraph() {
    val navController = rememberNavController()
    Scaffold(bottomBar = { MyBottomNavigationBar(navController) }) { padding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding),
        ) {
            composable("${MyNavigationRoutes.HOME}") {
                HomeScreen(onAddBtnClicked = { navController.navigate("${MyNavigationRoutes.ADD_ITEM}") })
            }
            composable("${MyNavigationRoutes.ADD_ITEM}") {
                AddItemScreen()
            }
            composable("${MyNavigationRoutes.FAVORITES}") {
                FavouritesScreen(onItemClick = { item ->
                    navController.navigate("${MyNavigationRoutes.FAVORITE}?title=${item.title}&description=${item.description}")
                })
            }
            composable(
                route = "${MyNavigationRoutes.FAVORITE}?title={title}&description={description}",
                arguments = listOf(
                    navArgument("title") { type = NavType.StringType },
                    navArgument("description") { type = NavType.StringType }
                )
            ) {
                val title = it.arguments?.getString("title").orEmpty()
                val description = it.arguments?.getString("description").orEmpty()
                FavouriteDetailScreen(title, description)
            }
            composable("${MyNavigationRoutes.SETTINGS}") {
                SettingScreen()
            }
        }
    }

}