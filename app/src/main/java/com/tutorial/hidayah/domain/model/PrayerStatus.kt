package com.tutorial.hidayah.domain.model

data class PrayerStatus(
    val date: String = "",
    val isFajrPerform: Boolean = false,
    val isDhuhrPerform: Boolean = false,
    val isAsrPerform: Boolean = false,
    val isMaghribPerform: Boolean = false,
    val isIshaPerform: Boolean = false,
)