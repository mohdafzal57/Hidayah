package com.tutorial.hidayah.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MandatoryPrayersDao {

    @Query("SELECT * FROM mandatory_prayer WHERE date = :date")
    suspend fun getPrayerStatusByDate(date: String): MandatoryPrayersEntity?

    @Query("SELECT * FROM mandatory_prayer")
    fun getAllPrayerStatuses(): Flow<List<MandatoryPrayersEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllPrayerStatus(prayerStatuses: List<MandatoryPrayersEntity>)

    @Update
    suspend fun updatePrayerStatus(prayerStatus: MandatoryPrayersEntity)
}

