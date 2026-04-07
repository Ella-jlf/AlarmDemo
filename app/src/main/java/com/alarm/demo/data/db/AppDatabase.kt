package com.alarm.demo.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.alarm.demo.data.db.entity.PhotoDto

const val DATABASE_NAME = "alarm-database"

@Database(
    version = 1,
    entities = [PhotoDto::class],
)

abstract class AppDatabase : RoomDatabase() {
    abstract fun getPhotoDao(): PhotoDao
}