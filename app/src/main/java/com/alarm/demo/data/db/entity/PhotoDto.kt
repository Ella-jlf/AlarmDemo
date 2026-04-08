package com.alarm.demo.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity
data class PhotoDto(

    @PrimaryKey
    var id: String = UUID.randomUUID().toString(),

    @ColumnInfo
    var fileName: String? = null,
    @ColumnInfo
    var path: String? = null,
    @ColumnInfo
    var date: Long? = null,
    @ColumnInfo
    var latitude: Double? = null,
    @ColumnInfo
    var longitude: Double? = null,
)