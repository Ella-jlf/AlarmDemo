package com.alarm.demo.presentation.main.compose

import androidx.compose.runtime.Composable
import androidx.compose.ui.viewinterop.AndroidView
import com.alarm.demo.presentation.main.PhotoState
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.mapview.MapView

@Composable
fun MapScreen(
    state: PhotoState
) {

    AndroidView(

        factory = { context ->

            val mapView = MapView(context)


            val lat = state.photoCurrent?.latitude
            val lon = state.photoCurrent?.longitude

            if (lat != null && lon != null) {
                val point = Point(lat, lon)

                mapView.map.mapObjects.addPlacemark(point)

                mapView.map.move(
                    CameraPosition(point, 15f, 0f, 0f)
                )
            }

            mapView
        }
    )
}