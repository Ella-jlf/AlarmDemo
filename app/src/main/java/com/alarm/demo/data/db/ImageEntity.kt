package com.alarm.demo.data.db

import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.PrimaryKey
import java.util.UUID

class ImageEntity : RealmObject {

    @PrimaryKey
    var id: String = UUID.randomUUID().toString()

    var fileName: String = ""
    var path: String = ""

    var date: Long = 0

    var latitude: Double = 0.0
    var longitude: Double = 0.0
}