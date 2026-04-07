package com.alarm.demo.di

import androidx.room.Room
import com.alarm.demo.data.db.AppDatabase
import com.alarm.demo.data.db.DATABASE_NAME
import org.koin.core.module.Module
import org.koin.dsl.module

internal fun dbModule(): Module = module {
    single {
        Room.databaseBuilder(get(), AppDatabase::class.java, DATABASE_NAME)
            /*.addMigrations(object : Migration(1, 2) {
                override fun migrate(database: SupportSQLiteDatabase) {
                    database.execSQL("ALTER TABLE UserDto ADD COLUMN unit INT NOT NULL DEFAULT 0")
                }
            })*/
            .build()
    }
    //room migrate to dataModule
    single { get<AppDatabase>().getPhotoDao() }
}
