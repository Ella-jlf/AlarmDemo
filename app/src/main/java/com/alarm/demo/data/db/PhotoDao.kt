package com.alarm.demo.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.alarm.demo.data.db.entity.PhotoDto

@Dao
interface PhotoDao {

    @Insert
    suspend fun add(photo: PhotoDto)

    @Query("DELETE FROM PhotoDto WHERE id = :photoId")
    suspend fun delete(photoId: String)

    @Update()
    suspend fun update(record: PhotoDto)

    @Query("SELECT * FROM PhotoDto")
    suspend fun getAll(): List<PhotoDto>
}