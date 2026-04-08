package com.alarm.demo.presentation.main.history

import com.alarm.demo.domain.entity.Photo

data class HistoryState(
    val photoList: List<Photo> = emptyList(),
    val photoCurrent: Photo? = null,
)