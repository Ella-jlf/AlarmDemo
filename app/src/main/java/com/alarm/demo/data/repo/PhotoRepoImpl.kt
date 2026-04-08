package com.alarm.demo.data.repo

import com.alarm.demo.data.db.PhotoDao
import com.alarm.demo.data.mapper.toDTO
import com.alarm.demo.data.mapper.toDomain
import com.alarm.demo.domain.entity.Photo
import com.alarm.demo.domain.repo.PhotoRepo

import android.Manifest
import android.content.Context
import android.content.Intent
import androidx.exifinterface.media.ExifInterface
import android.net.Uri
import android.provider.OpenableColumns
import androidx.annotation.RequiresPermission
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.UUID


class PhotoRepoImpl(
    private val photoDao: PhotoDao,
    private val context: Context
) : PhotoRepo {
    override suspend fun savePhoto(photo: Photo) {
        photoDao.add(photo.toDTO())
    }

    override suspend fun getPhotoList(): List<Photo> {
        return photoDao.getAll().map { it.toDomain() }
    }

    override suspend fun deletePhoto(photoId: String) {
        photoDao.delete(photoId)
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override suspend fun readPhotoMeta(uri: Uri): Photo {
        context.grantUriPermission(
            context.packageName,
            uri,
            Intent.FLAG_GRANT_READ_URI_PERMISSION
        )

        val inputStream = context.contentResolver.openInputStream(uri)!!
        val exif = ExifInterface(inputStream)

        val dateString = exif.getAttribute(ExifInterface.TAG_DATETIME_ORIGINAL)
        val dateLong = dateString?.let {
            val sdf = SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US)
            sdf.parse(it)?.time
        }

        val latLong = FloatArray(2)
        val hasLocation = exif.getLatLong(latLong)

        var latitude = if (hasLocation) latLong[0].toDouble() else null
        var longitude = if (hasLocation) latLong[1].toDouble() else null

        if (latitude == null || longitude == null) {
            val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
            val location = fusedLocationClient.lastLocation.await()
            if (location != null) {
                latitude = location.latitude
                longitude = location.longitude
            }
        }

        val fileName: String = UUID.randomUUID().toString()

        return Photo(
            date = dateLong,
            latitude = latitude,
            longitude = longitude,
            fileName = fileName,
            path = uri.toString(),
            id = ""
        )
    }
}