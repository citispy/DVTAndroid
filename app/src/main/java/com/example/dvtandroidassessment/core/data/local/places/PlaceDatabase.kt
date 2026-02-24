package com.example.dvtandroidassessment.core.data.local.places

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [PlaceEntity::class],
    version = 1
)
abstract class PlaceDatabase: RoomDatabase() {

    abstract fun placesDao(): PlacesDao

    companion object{
        const val DB_NAME = "places.db"
    }
}