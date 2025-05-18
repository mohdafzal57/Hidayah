package com.tutorial.hidayah.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        PrayerTimingsEntity::class,
        NoteEntity::class,
        MandatoryPrayersEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract val prayerTimingsDao: PrayerTimingsDao
    abstract fun noteDao(): NoteDao
    abstract fun mandatoryPrayersDao(): MandatoryPrayersDao

}