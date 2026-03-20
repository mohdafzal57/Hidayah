package com.tutorial.hidayah.data.mapper

import com.tutorial.hidayah.data.local.PrayerStatusEntity
import com.tutorial.hidayah.data.local.PrayerTimingsEntity
import com.tutorial.hidayah.data.remote.dto.PrayerData
import com.tutorial.hidayah.domain.model.PrayerDay
import com.tutorial.hidayah.domain.model.PrayerName
import com.tutorial.hidayah.domain.model.PrayerTime


fun PrayerData.toPrayerDay(status: PrayerStatusEntity): PrayerDay {
    return PrayerDay(
        date = date.readable,
        prayers = listOf(
            PrayerTime(PrayerName.FAJR, timings.fajr ?: "", status.isFajrPerformed),
            PrayerTime(PrayerName.SUNRISE, timings.sunrise ?: "", false),
            PrayerTime(PrayerName.ZOHR, timings.dhuhr ?: "", status.isDhuhrPerformed),
            PrayerTime(PrayerName.ASR, timings.asr ?: "", status.isAsrPerformed),
            PrayerTime(PrayerName.SUNSET, timings.sunset ?: "", false),
            PrayerTime(PrayerName.MAGHRIB, timings.maghrib ?: "", status.isMaghribPerformed),
            PrayerTime(PrayerName.ISHA, timings.isha ?: "", status.isIshaPerformed)
        )
    )
}

fun PrayerTimingsEntity.toPrayerDay(status: PrayerStatusEntity): PrayerDay {
    return PrayerDay(
        date = date,
        prayers = listOf(
            PrayerTime(PrayerName.FAJR, fajr, status.isFajrPerformed),
            PrayerTime(PrayerName.SUNRISE, sunrise, false),
            PrayerTime(PrayerName.ZOHR, dhuhr, status.isDhuhrPerformed),
            PrayerTime(PrayerName.ASR, asr, status.isAsrPerformed),
            PrayerTime(PrayerName.SUNSET, sunset, false),
            PrayerTime(PrayerName.MAGHRIB, maghrib, status.isMaghribPerformed),
            PrayerTime(PrayerName.ISHA, isha, status.isIshaPerformed)
        )
    )
}

fun PrayerData.toPrayerTimingsEntity() = PrayerTimingsEntity(
    date = date.readable,
    fajr = timings.fajr ?: "",
    sunrise = timings.sunrise ?: "",
    dhuhr = timings.dhuhr ?: "",
    asr = timings.asr ?: "",
    maghrib = timings.maghrib ?: "",
    isha = timings.isha ?: "",
    sunset = timings.sunset ?: ""
)
