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

@RequiresApi(Build.VERSION_CODES.O)
fun PrayerTimingsEntity.toPrayerTimings(): PrayerTimings {

    return PrayerTimings(
        date = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)),
        fajr = convertToLocalTime(fajr),
        sunrise = convertToLocalTime(sunrise),
        dhuhr = convertToLocalTime(dhuhr),
        asr = convertToLocalTime(asr),
        sunset = convertToLocalTime(sunset),
        maghrib = convertToLocalTime(maghrib),
        isha = convertToLocalTime(isha)
    )
}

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
@RequiresApi(Build.VERSION_CODES.O)
private fun convertToLocalTime(utcTime: String): LocalTime {
    val cleanedTime = utcTime.substringBefore(" ") // Remove "(IST)" or any extra text
    val formatter = DateTimeFormatter.ofPattern("HH:mm")

    return LocalTime.parse(cleanedTime, formatter)
}
