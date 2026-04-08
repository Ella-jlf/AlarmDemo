package com.alarm.demo.domain.repo

import com.alarm.demo.domain.entity.Photo

interface PhotoRepo {

    suspend fun savePhoto(photo: Photo)
    suspend fun getPhotoList(): List<Photo>
    suspend fun deletePhoto(photoId: String)
}