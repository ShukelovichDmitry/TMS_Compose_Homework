package com.example.tms_android_homework.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun MyBottomNavigationBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route.orEmpty()
    val navigationBarItems = getNavigationBarItems()
    NavigationBar {
        navigationBarItems.forEach { navigationBarItem ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = navigationBarItem.icon,
                        contentDescription = null,
                    )
                },
                selected = currentRoute.equals(navigationBarItem.route),
                label = { Text(text = navigationBarItem.name) },
                onClick = {
                    navController.navigate(navigationBarItem.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}