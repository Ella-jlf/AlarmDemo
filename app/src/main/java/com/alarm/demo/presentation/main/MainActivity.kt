package com.alarm.demo.presentation.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.alarm.demo.presentation.main.ui.theme.AlarmDemoTheme
import com.yandex.mapkit.MapKitFactory

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MapKitFactory.initialize(this)
        enableEdgeToEdge()
        setContent {
            AlarmDemoTheme {
                MainScreen()
            }
        }
    }
}