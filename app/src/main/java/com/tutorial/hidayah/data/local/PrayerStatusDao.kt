package com.tutorial.hidayah.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PrayerStatusDao {
    @Query("SELECT * FROM prayer_status")
    fun observeAllPrayerStatuses(): Flow<List<PrayerStatusEntity>>

    @Query("SELECT * FROM prayer_status WHERE date = :date")
    suspend fun getPrayerStatusForDate(date: String): PrayerStatusEntity?

//    @Query("SELECT * FROM prayer_status WHERE prayerName = :prayerName AND date BETWEEN :startDate AND :endDate")
//    fun getPrayerStatusForPrayerInRange(prayerName: String, startDate: String, endDate: String): Flow<List<PrayerStatusEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPrayerStatus(prayerStatus: PrayerStatusEntity)

//    @Query("SELECT status, COUNT(*) as count FROM prayer_status WHERE date BETWEEN :startDate AND :endDate GROUP BY status")
//    fun getPrayerStatusStats(startDate: String, endDate: String): Flow<List<PrayerStatusStats>>
}

//data class PrayerStatusStats(val status: String, val count: Int)


