package com.alarm.demo.domain.usecase

import com.alarm.demo.domain.entity.Photo
import com.alarm.demo.domain.repo.PhotoRepo

class GetPhotoUseCase(
    private val repository: PhotoRepo
) {

    suspend operator fun invoke(): List<Photo> {
        return repository.getPhotoList()
    }
}