package com.tutorial.hidayah.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        PrayerTimingsEntity::class,
        NoteEntity::class,
        PrayerStatusEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun noteDao(): NoteDao
    abstract fun prayerStatusDao(): PrayerStatusDao

    abstract fun prayerTimingsDao(): PrayerTimingsDao
}