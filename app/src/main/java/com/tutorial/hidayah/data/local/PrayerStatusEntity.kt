package com.tutorial.hidayah.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prayer_status")
data class PrayerStatusEntity(
    @PrimaryKey val date: String,
    val isFajrPerformed: Boolean = false,
    val isDhuhrPerformed: Boolean = false,
    val isAsrPerformed: Boolean = false,
    val isMaghribPerformed: Boolean = false,
    val isIshaPerformed: Boolean = false
)

