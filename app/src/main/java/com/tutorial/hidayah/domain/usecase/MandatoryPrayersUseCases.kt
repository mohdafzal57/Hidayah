package com.tutorial.hidayah.domain.usecase

import com.tutorial.hidayah.domain.model.MandatoryPrayers
import com.tutorial.hidayah.domain.repository.MandatoryPrayersRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetPrayerStatusByDateUseCase(private val repository: MandatoryPrayersRepository) {
    suspend operator fun invoke(date: String): MandatoryPrayers? {
        return repository.getPrayerStatusByDate(date)
    }
}

@Singleton
class GetPrayerStatusesUseCase(private val repository: MandatoryPrayersRepository) {
    operator fun invoke(): Flow<List<MandatoryPrayers>> {
        return repository.getPrayerStatuses()
    }
}

@Singleton
class InsertPrayerStatusesUseCase(private val repository: MandatoryPrayersRepository) {
    suspend operator fun invoke(prayers: List<MandatoryPrayers>) {
        repository.insertAllPrayerStatus(prayers)
    }
}

@Singleton
class UpdatePrayerStatusUseCase @Inject constructor(private val repository: MandatoryPrayersRepository) {
    suspend operator fun invoke(prayer: MandatoryPrayers) {
        repository.updatePrayerStatus(prayer)
    }
}
