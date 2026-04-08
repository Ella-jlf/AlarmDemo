package com.alarm.demo.presentation.main.home

import com.alarm.demo.domain.entity.Photo

data class HomeState(
    val photoList: List<Photo> = emptyList(),
    val photoCurrent: Photo? = null,
)