package com.alarm.demo.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity
class PhotoDto {

    @PrimaryKey
    var id: String = UUID.randomUUID().toString()

    @ColumnInfo
    var fileName: String = ""
    @ColumnInfo
    var path: String = ""
    @ColumnInfo
    var date: Long = 0
    @ColumnInfo
    var latitude: Double = 0.0
    @ColumnInfo
    var longitude: Double = 0.0
}