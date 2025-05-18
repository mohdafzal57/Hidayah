package com.tutorial.hidayah.presentation.screens.home.salahdata

import javax.inject.Inject

class SalahRepository @Inject constructor(private val salahDao: SalahDao) {
    // Get all Salah times with pagination
    suspend fun getPaginatedAwqat(limit: Int, offset: Int): List<SalahTimes> {
        return salahDao.getPaginatedAwqat(limit, offset)
    }

    // Insert all Salah times
    suspend fun insertAllSalahTimes(namazAwqat: List<SalahTimes>) {
        salahDao.insertAll(namazAwqat)
    }

    // Check if database has any records
    suspend fun getRecordCount(): Int {
        return salahDao.getCount()
    }

    // Update a specific Namaz record
    suspend fun updateSalahCompletion(item: SalahTimes) {
        salahDao.updateSalahTimes(item)
    }
}
