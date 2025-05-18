package com.tutorial.hidayah.presentation.prayer_time_list

sealed class PrayerTimingsEvent {
    data object ScrollLeft : PrayerTimingsEvent()
    data object ScrollRight : PrayerTimingsEvent()
    data object ScrollToToday: PrayerTimingsEvent()
    data object togglePrayerStatus: PrayerTimingsEvent()
}