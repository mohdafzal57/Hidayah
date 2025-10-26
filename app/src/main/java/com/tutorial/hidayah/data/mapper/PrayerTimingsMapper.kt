package com.tutorial.hidayah.data.mapper

import android.os.Build
import androidx.annotation.RequiresApi
import com.tutorial.hidayah.data.local.PrayerTimingsEntity
import com.tutorial.hidayah.data.remote.dto.PrayerTimingsDto
import com.tutorial.hidayah.domain.model.PrayerTimings
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

fun PrayerTimingsDto.toPrayerTimingsEntity(date: String?): PrayerTimingsEntity {
    return PrayerTimingsEntity(
        date = date ?: "",
        fajr = fajr ?: "",
        sunrise = sunrise ?: "",
        dhuhr = dhuhr ?: "",
        asr = asr ?: "",
        sunset = sunset ?: "",
        maghrib = maghrib ?: "",
        isha = isha ?: ""
    )
}
