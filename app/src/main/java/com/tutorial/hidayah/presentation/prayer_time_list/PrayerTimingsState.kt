package com.tutorial.hidayah.presentation.prayer_time_list

import com.tutorial.hidayah.domain.model.PrayerTimings

data class PrayerTimingsState(
    val prayerTimings: List<PrayerTimings> = emptyList(),
    val isLoading: Boolean = false,
)
