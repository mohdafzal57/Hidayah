package com.tutorial.hidayah.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import com.tutorial.hidayah.data.local.MandatoryPrayersDao
import com.tutorial.hidayah.data.mapper.toDomain
import com.tutorial.hidayah.data.mapper.toEntity
import com.tutorial.hidayah.domain.model.MandatoryPrayers
import com.tutorial.hidayah.domain.repository.MandatoryPrayersRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@RequiresApi(Build.VERSION_CODES.O)
@Singleton
class MandatoryPrayersRepositoryImpl @Inject constructor(
    private val dao: MandatoryPrayersDao,
) : MandatoryPrayersRepository {

    override suspend fun getPrayerStatusByDate(date: String): MandatoryPrayers? {
        return dao.getPrayerStatusByDate(date)?.toDomain()
    }

    override fun getPrayerStatuses(): Flow<List<MandatoryPrayers>> {
        return dao.getAllPrayerStatuses().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertAllPrayerStatus(prayerStatuses: List<MandatoryPrayers>) {
        dao.insertAllPrayerStatus(prayerStatuses.map { it.toEntity() })
    }

    override suspend fun updatePrayerStatus(prayerStatus: MandatoryPrayers) {
        dao.updatePrayerStatus(prayerStatus.toEntity())
    }
}
