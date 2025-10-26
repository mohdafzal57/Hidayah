package com.tutorial.hidayah.presentation.prayer_time_list

import com.tutorial.hidayah.domain.model.PrayerName

sealed interface PrayerTimingsEvent {
    object LoadTimings : PrayerTimingsEvent
    data class FlagPrayer(val date: String, val prayerName: PrayerName, val isPerformed: Boolean) : PrayerTimingsEvent
}