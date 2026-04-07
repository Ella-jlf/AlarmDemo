package com.alarm.demo.domain.usecase

import com.alarm.demo.domain.entity.Photo
import com.alarm.demo.domain.repo.PhotoRepo

class SavePhotoUseCase(
    private val repository: PhotoRepo
) {

    suspend operator fun invoke(photo: Photo) {
        repository.savePhoto(photo)
    }
}