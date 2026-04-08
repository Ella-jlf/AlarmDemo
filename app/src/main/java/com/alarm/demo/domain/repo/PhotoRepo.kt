package com.alarm.demo.domain.repo

import android.net.Uri
import com.alarm.demo.domain.entity.Photo

interface PhotoRepo {

    suspend fun savePhoto(photo: Photo)
    suspend fun getPhotoList(): List<Photo>
    suspend fun deletePhoto(photoId: String)
    suspend fun readPhotoMeta(uri: Uri): Photo
}