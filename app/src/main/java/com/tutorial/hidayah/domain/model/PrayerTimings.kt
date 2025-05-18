package com.tutorial.hidayah.domain.model

import java.time.LocalDate
import java.time.LocalTime

data class PrayerTimings(
    val date: LocalDate,
    val fajr: LocalTime?,
    val sunrise: LocalTime?,
    val dhuhr: LocalTime?,
    val asr: LocalTime?,
    val sunset: LocalTime?,
    val maghrib: LocalTime?,
    val isha: LocalTime?,
) {
    /**
     * Returns a list of all available prayer times.
     * Null times are excluded.
     */
    fun getTimes(): List<LocalTime> {
        return listOfNotNull(fajr, sunrise, dhuhr, asr, sunset, maghrib, isha)
    }

    fun getNames(): List<String> {
        return listOf("Fajr", "Sunrise", "Dhuhr", "Asr", "Sunset", "Maghrib", "Isha")
    }
}
