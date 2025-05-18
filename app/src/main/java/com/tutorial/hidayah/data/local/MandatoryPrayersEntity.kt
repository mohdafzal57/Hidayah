package com.tutorial.hidayah.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("mandatory_prayer")
data class MandatoryPrayersEntity(
    @PrimaryKey
    val date: String,
    val isFajrPerform: Boolean,
    val isDhuhrPerform: Boolean,
    val isAsrPerform: Boolean,
    val isMaghribPerform: Boolean,
    val isIshaPerform: Boolean,
)
