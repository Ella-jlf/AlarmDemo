package com.alarm.demo.presentation.main.home

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.FileProvider
import androidx.core.net.toUri
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.alarm.demo.domain.entity.Photo
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import org.koin.androidx.compose.koinViewModel
import org.orbitmvi.orbit.compose.collectAsState
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@SuppressLint("MissingPermission")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CameraScreen() {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val viewModel: HomeViewModel = koinViewModel()
    val state: HomeState by viewModel.collectAsState()

    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success: Boolean ->
        if (success) {
            pendingCameraUri?.let {
                viewModel.onPhotoSaved(it)
            }
            pendingCameraUri = null
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.all { it.value }
        if (allGranted) {
            val uri = createImageUri(context)
            pendingCameraUri = uri
            cameraLauncher.launch(uri)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        AndroidView(
            factory = { context ->
                val mapView = MapView(context)
                mapView.onCreate(Bundle())
                mapView.getMapAsync { googleMap ->

                    state.photoList.forEach { photo ->
                        val lat = photo.latitude
                        val lon = photo.longitude
                        if (lat != null && lon != null) {
                            val position = LatLng(lat, lon)
                            val marker = googleMap.addMarker(
                                MarkerOptions().position(position)
                            )
                            marker?.tag = photo
                            marker?.title = photo.fileName
                        }
                    }
                    var lastClickTime = 0L
                    val DOUBLE_CLICK_DELAY = 300L


                    googleMap.setOnMarkerClickListener { marker ->
                        val currentTime = System.currentTimeMillis()
                        val photo = marker.tag as? Photo

                        if (currentTime - lastClickTime < DOUBLE_CLICK_DELAY) {
                            photo?.let {
                                googleMap.animateCamera(
                                    CameraUpdateFactory.newLatLngZoom(marker.position, 18f)
                                )
                            }
                        } else {
                            photo?.let {
                                if (photo.path != null) {
                                    val intent = Intent(Intent.ACTION_VIEW).apply {
                                        setDataAndType(
                                            photo.path.toUri(),
                                            context.contentResolver.getType(photo.path.toUri())
                                        )
                                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                    }
                                    context.startActivity(
                                        Intent.createChooser(
                                            intent,
                                            "Open with"
                                        )
                                    )
                                }
                            }
                        }

                        lastClickTime = currentTime
                        true // consume click
                    }

                    state.photoCurrent?.let { current ->
                        val lat = current.latitude
                        val lon = current.longitude
                        if (lat != null && lon != null) {
                            val position = LatLng(lat, lon)
                            val cameraUpdate = CameraUpdateFactory.newLatLngZoom(position, 15f)
                            googleMap.moveCamera(cameraUpdate)
                        }
                    }

                    googleMap.uiSettings.isZoomControlsEnabled = true
                }
                mapView
            },
            update = { mapView ->
                mapView.getMapAsync { googleMap ->
                    // you can update map if state changes
                }
            }
        )

        FloatingActionButton(
            onClick = {
                cameraPermissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.CAMERA,
                        Manifest.permission.ACCESS_FINE_LOCATION,
                    )
                )
            },
            modifier = Modifier
                .size(80.dp)
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Default.AddCircle, contentDescription = "Take Photo")
        }
    }
}

fun createImageUri(context: Context): Uri {
    val subDir = "images"
    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(Date())
    val targetDir = File(context.filesDir, subDir).apply { mkdirs() }
    val targetFile = File(targetDir, "IMG_$timeStamp.jpg")
    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        targetFile
    )
}