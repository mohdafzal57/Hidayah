package com.tutorial.hidayah.presentation.screens.home.salahdata

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Update

@Entity(tableName = "salah_table")
data class SalahTimes(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String,
    val fajr: String,
    val sunrise: String,
    val dhuhr: String,
    val asr: String,
    val maghrib: String,
    val isha: String,
    var fajrCompleted: Boolean = false,
    var sunriseCompleted: Boolean = false,
    var dhuhrCompleted: Boolean = false,
    var asrCompleted: Boolean = false,
    var maghribCompleted: Boolean = false,
    var ishaCompleted: Boolean = false
)



@Dao
interface SalahDao {
    @Query("SELECT * FROM salah_table LIMIT :limit OFFSET :offset")
    suspend fun getPaginatedAwqat(limit: Int, offset: Int): List<SalahTimes>

    @Update
    suspend fun updateSalahTimes(salahTimes: SalahTimes)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(salahTimes: List<SalahTimes>)

    @Query("SELECT COUNT(*) FROM salah_table")
    suspend fun getCount(): Int
}
