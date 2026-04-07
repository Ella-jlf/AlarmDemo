package com.alarm.demo.domain.repo

import com.alarm.demo.domain.entity.Photo

interface PhotoRepo {

    fun savePhoto(photoRepo: Photo)
    fun getPhotoList(): List<Photo>
}