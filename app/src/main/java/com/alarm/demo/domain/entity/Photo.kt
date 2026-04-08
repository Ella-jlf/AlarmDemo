package com.alarm.demo.domain.entity

data class Photo(
    val id: String,
    val fileName: String?,
    val path: String?,
    val date: Long?,
    val latitude: Double?,
    val longitude: Double?
)