package com.tutorial.hidayah.domain.repository


import com.tutorial.hidayah.domain.model.MandatoryPrayers
import kotlinx.coroutines.flow.Flow

interface MandatoryPrayersRepository {

    suspend fun getPrayerStatusByDate(date: String): MandatoryPrayers?
    fun getPrayerStatuses(): Flow<List<MandatoryPrayers>>
    suspend fun insertAllPrayerStatus(prayerStatuses: List<MandatoryPrayers>)
    suspend fun updatePrayerStatus(prayerStatus: MandatoryPrayers)
}
