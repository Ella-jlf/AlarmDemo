package com.alarm.demo.data.mapper

import androidx.core.net.toUri
import com.alarm.demo.data.db.entity.PhotoDto
import com.alarm.demo.domain.entity.Photo


fun Photo.toDTO(): PhotoDto {
    return PhotoDto(
        fileName = fileName,
        path = path,
        latitude = latitude,
        longitude = longitude,
        date = date
    )
}

fun PhotoDto.toDomain(): Photo {
    return Photo(
        fileName = fileName,
        path = path,
        latitude = latitude,
        longitude = longitude,
        date = date,
        id = id
    )
}