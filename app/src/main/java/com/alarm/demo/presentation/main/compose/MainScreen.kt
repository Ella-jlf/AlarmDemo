package com.alarm.demo.presentation.main.compose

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
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.alarm.demo.presentation.main.PhotoState
import com.alarm.demo.presentation.main.PhotoViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.MultiplePermissionsState
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun MainScreen() {

    val navController = rememberNavController()
    val currentScreen by navController.currentBackStackEntryAsState()

    val permissions = mutableListOf(
        Manifest.permission.CAMERA,
        Manifest.permission.READ_EXTERNAL_STORAGE,
        Manifest.permission.WRITE_EXTERNAL_STORAGE
    )
    val multiplePermissions = rememberMultiplePermissionsState(
        permissions = permissions
    )

    LaunchedEffect(Unit) {
        if (!multiplePermissions.allPermissionsGranted) {
            multiplePermissions.launchMultiplePermissionRequest()
        }
    }


    val viewModel: PhotoViewModel = koinViewModel()
    val state: PhotoState by viewModel.collectAsState()

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .padding(WindowInsets.systemBars.asPaddingValues()),
        color = MaterialTheme.colorScheme.background
    ) {
        NavHost(
            navController = navController,
            startDestination = Screen.Camera
        ) {
            composable<Screen.Camera> {
                CameraScreen(
                    viewModel::onPhotoSaved,
                    viewModel.getOutputDirectory(LocalContext.current),
                    state
                )
            }
            composable<Screen.History> {
                HistoryScreen(state)
            }
            composable<Screen.Map> {
                MapScreen(state)
            }
            composable<Screen.Setting> {
                SettingScreen { }
            }

        }
    }
}

@OptIn(ExperimentalPermissionsApi::class)
private fun checkPermissions(multiplePermissions: MultiplePermissionsState) {
    if (!multiplePermissions.allPermissionsGranted) {
        multiplePermissions.launchMultiplePermissionRequest()
    }
}

sealed class Screen() {
    @kotlinx.serialization.Serializable
    object Camera : Screen()

    @kotlinx.serialization.Serializable
    data class History(val search: String) : Screen()

    @kotlinx.serialization.Serializable
    data class Map(val lon: Long, val lat: Long) : Screen()

    @Serializable
    object Setting : Screen()
}
