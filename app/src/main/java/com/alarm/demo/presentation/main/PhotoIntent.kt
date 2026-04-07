package com.alarm.demo.presentation.main

import com.alarm.demo.domain.entity.Photo

sealed class PhotoIntent {

    object LoadPhotos : PhotoIntent()
    data class Search(val search: String) : PhotoIntent()
    data class SelectPhoto(val photo: Photo) : PhotoIntent()
}