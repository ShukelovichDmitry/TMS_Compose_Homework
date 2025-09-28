package com.example.tms_android_homework.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tms_android_homework.navigation.MyNavGraph
import com.example.tms_android_homework.presentation.ui.theme.TMS_Compose_HomeworkTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TMS_Compose_HomeworkTheme {
                MyNavGraph()
            }
        }
    }
}