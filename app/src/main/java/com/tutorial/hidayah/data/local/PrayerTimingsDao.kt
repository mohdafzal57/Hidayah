package com.tutorial.hidayah.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PrayerTimingsDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrayerTimings(
        prayerTimings: List<PrayerTimingsEntity>
    )

    @Query("SELECT * FROM prayer_times")
    suspend fun getPrayerTimings(): List<PrayerTimingsEntity>

    @Query("DELETE FROM prayer_times")
    suspend fun clearPrayerTimings()

}