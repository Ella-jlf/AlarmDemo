package com.alarm.demo.utils

import android.content.Context
import androidx.exifinterface.media.ExifInterface
import android.net.Uri
import android.provider.OpenableColumns
import androidx.core.content.FileProvider
import com.alarm.demo.domain.entity.Photo
import java.text.SimpleDateFormat
import java.util.Locale

fun Context.readPhotoMeta(uri: Uri): Photo {
    val inputStream = this.contentResolver.openInputStream(uri)!!
    val exif = ExifInterface(inputStream)

    val dateString = exif.getAttribute(ExifInterface.TAG_DATETIME_ORIGINAL)

    val dateLong = dateString?.let {
        val sdf = SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US)
        sdf.parse(it)?.time
    }

    val latLong = FloatArray(2)
    val hasLocation = exif.getLatLong(latLong)

    val latitude = if (hasLocation) latLong[0].toDouble() else null
    val longitude = if (hasLocation) latLong[1].toDouble() else null

    var fileName: String? = null
    this.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
        val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
        if (cursor.moveToFirst()) {
            fileName = cursor.getString(index)
        }
    }

    return Photo(
        date = dateLong,
        latitude = latitude,
        longitude = longitude,
        fileName = fileName,
        path = uri.toString(),
        id = ""
    )
}