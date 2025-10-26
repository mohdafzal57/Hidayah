package com.tutorial.hidayah.domain.model



data class PrayerDay(
    val date: String,
    val prayers: List<PrayerTime>
)

data class PrayerTime(
    val name: PrayerName,
    val time: String,
    val isPerformed: Boolean
)

enum class PrayerName(val value: String) {
    FAJR("Fajr"),
    SUNRISE("Sunrise"),
    ZOHR("Zohr"),
    ASR("Asr"),
    SUNSET("Sunset"),
    MAGHRIB("Maghrib"),
    ISHA("Isha"),
}
