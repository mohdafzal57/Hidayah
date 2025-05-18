package com.tutorial.hidayah.di

import com.tutorial.hidayah.data.repository.MandatoryPrayersRepositoryImpl
import com.tutorial.hidayah.data.repository.PrayerTimingsRepositoryImpl
import com.tutorial.hidayah.domain.repository.MandatoryPrayersRepository
import com.tutorial.hidayah.domain.repository.PrayerTimingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindPrayerTimingRepository(
        prayerTimingsRepository: PrayerTimingsRepositoryImpl
    ): PrayerTimingsRepository

    @Binds
    @Singleton
    abstract fun bindMandatoryPrayersRepository(
        mandatoryPrayersRepository: MandatoryPrayersRepositoryImpl
    ): MandatoryPrayersRepository

}