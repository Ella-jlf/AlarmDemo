package com.alarm.demo.presentation.main

import com.alarm.demo.domain.entity.Photo

data class PhotoState(

    val photoList: List<Photo> = emptyList(),
    val photoCurrent: Photo? = null,
    )