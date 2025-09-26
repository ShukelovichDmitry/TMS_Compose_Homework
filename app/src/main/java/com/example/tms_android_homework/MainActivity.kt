package com.example.tms_android_homework

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tms_android_homework.navigation.MyNavGraph
import com.example.tms_android_homework.ui.theme.TMS_Compose_HomeworkTheme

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