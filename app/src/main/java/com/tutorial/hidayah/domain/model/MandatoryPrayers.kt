package com.tutorial.hidayah.domain.model

import java.time.LocalDate

data class MandatoryPrayers(
    val date: LocalDate,
    val isFajrPerform: Boolean,
    val isDhuhrPerform: Boolean,
    val isAsrPerform: Boolean,
    val isMaghribPerform: Boolean,
    val isIshaPerform: Boolean,
){
    fun getPrayerNames(): List<String> {
        return listOf("Fajr","Dhuhr","Asr","Maghrib","Isha")
    }
}
