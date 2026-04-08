package com.alarm.demo.presentation.main

import android.Manifest
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.alarm.demo.presentation.main.history.HistoryScreen
import com.alarm.demo.presentation.main.settings.SettingScreen
import com.alarm.demo.presentation.main.home.CameraScreen
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.MultiplePermissionsState
import com.google.accompanist.permissions.rememberMultiplePermissionsState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun MainScreen() {

    val navController = rememberNavController()
    val currentScreen by navController.currentBackStackEntryAsState()

    val permissions = mutableListOf(
        Manifest.permission.READ_EXTERNAL_STORAGE,
        Manifest.permission.WRITE_EXTERNAL_STORAGE,
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_BACKGROUND_LOCATION
    )
    val multiplePermissions = rememberMultiplePermissionsState(
        permissions = permissions
    )

    LaunchedEffect(Unit) {
        if (!multiplePermissions.allPermissionsGranted) {
            multiplePermissions.launchMultiplePermissionRequest()
        }
    }


    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.systemBars.asPaddingValues()),
        color = MaterialTheme.colorScheme.background
    ) {
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route
        ) {
            composable(Screen.Home.route) {
                CameraScreen()
            }
            composable(Screen.History.route) {
                HistoryScreen()
            }
            composable(Screen.Setting.route) {
                SettingScreen { }
            }

        }
        MainBottomBar(navController)
    }
}

@OptIn(ExperimentalPermissionsApi::class)
private fun checkPermissions(multiplePermissions: MultiplePermissionsState) {
    if (!multiplePermissions.allPermissionsGranted) {
        multiplePermissions.launchMultiplePermissionRequest()
    }
}

sealed class Screen(val route: String) {
    object Home : Screen("Home")

    object History : Screen("History")

    object Setting : Screen("Settings")
}
