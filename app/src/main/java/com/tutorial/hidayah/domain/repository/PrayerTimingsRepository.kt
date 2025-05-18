package com.tutorial.hidayah.domain.repository

import com.tutorial.hidayah.domain.model.PrayerTimings
import com.tutorial.hidayah.utils.Resource
import kotlinx.coroutines.flow.Flow

interface PrayerTimingsRepository {

    suspend fun getPrayerTimings(
        year: Int,
        month: Int,
        country: String,
        city: String,
        method: Int,
    ): Flow<Resource<List<PrayerTimings>>>
}