package com.alarm.demo.data.repo

import com.alarm.demo.data.db.PhotoDao
import com.alarm.demo.data.mapper.toDTO
import com.alarm.demo.data.mapper.toDomain
import com.alarm.demo.domain.entity.Photo
import com.alarm.demo.domain.repo.PhotoRepo

class PhotoRepoImpl(
    private val photoDao: PhotoDao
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
}