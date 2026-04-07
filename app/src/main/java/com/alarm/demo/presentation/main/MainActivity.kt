package com.alarm.demo.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.alarm.demo.presentation.main.compose.MainScreen
import com.alarm.demo.presentation.main.ui.theme.AlarmDemoTheme

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            AlarmDemoTheme {
                MainScreen()
            }
        }
    }
}