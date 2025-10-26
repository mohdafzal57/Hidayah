package com.tutorial.hidayah.domain.model

import java.time.LocalDate
import java.time.LocalTime

data class PrayerTimings(
    val date: String,
    val fajr: String,
    val sunrise: String,
    val dhuhr: String,
    val asr: String,
    val sunset: String,
    val maghrib: String,
    val isha: String
)