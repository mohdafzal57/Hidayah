package com.tutorial.hidayah.data.remote.dto

data class PrayerTimingsResponse(
    val data: List<PrayerData>
)

data class PrayerData(
    val timings: PrayerTimingsDto,
    val date: PrayerDate,
)
data class PrayerDate(
    val readable: String,
    val timestamp: String,
    val hijri: HijriInfo,
)
data class HijriInfo(
    val date: String,
    val format: String,
    val day: String,
    val month: HijriMonth,
    val year: String,
)
data class HijriMonth(
    val number: String,
    val en: String,
    val ar: String,
    val days: String,
)
