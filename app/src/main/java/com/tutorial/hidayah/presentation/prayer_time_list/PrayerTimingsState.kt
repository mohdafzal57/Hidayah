package com.tutorial.hidayah.presentation.prayer_time_list

import com.tutorial.hidayah.domain.model.PrayerDay

data class PrayerTimingsState(
    val isLoading: Boolean = false,
    val days: List<PrayerDay> = emptyList(),
    val error: String? = null
)
