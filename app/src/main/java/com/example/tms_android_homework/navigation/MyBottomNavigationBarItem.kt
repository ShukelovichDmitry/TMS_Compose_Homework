package com.example.tms_android_homework.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

data class MyBottomNavigationBarItem(
    val route: String,
    val name: String,
    val icon: ImageVector
)

fun getNavigationBarItems() = listOf(
    MyBottomNavigationBarItem(MyNavigationRoutes.HOME.toString(), "Главная", Icons.Default.Home),
    MyBottomNavigationBarItem(MyNavigationRoutes.FAVORITES.toString(), "Любимые", Icons.Default.Favorite),
    MyBottomNavigationBarItem(MyNavigationRoutes.SETTINGS.toString(), "Настройки", Icons.Default.Settings)
)