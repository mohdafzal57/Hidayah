package com.tutorial.hidayah.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.tutorial.hidayah.data.local.AppDatabase
import com.tutorial.hidayah.data.local.PrayerStatusDao
import com.tutorial.hidayah.data.local.PrayerTimingsDao
import com.tutorial.hidayah.data.remote.NetworkMonitor
import com.tutorial.hidayah.data.remote.PrayerTimingsApi
import com.tutorial.hidayah.data.repository.PrayerRepository
import com.tutorial.hidayah.utils.DATABASE_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePrayerTimingApi(): PrayerTimingsApi {
        return Retrofit.Builder()
            .baseUrl(PrayerTimingsApi.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create()
    }

    @Provides
    @Singleton
    fun providePrayerTimingsDatabase(
        app: Application
    ): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideContext(application: Application): Context {
        return application.applicationContext
    }

    @Provides
    fun provideNoteDao(database: AppDatabase) = database.noteDao()

    @Provides
    fun providePrayerStatusDao(database: AppDatabase) = database.prayerStatusDao()

    @Provides
    fun providePrayerTimingsDao(database: AppDatabase) = database.prayerTimingsDao()

    @Provides
    @Singleton
    fun providePrayerTimingsRepository(
        api: PrayerTimingsApi,
        prayerStatusDao: PrayerStatusDao,
        prayerTimingsDao: PrayerTimingsDao,
        networkMonitor: NetworkMonitor
        ): PrayerRepository = PrayerRepository(
        api = api,
        prayerStatusDao = prayerStatusDao,
        prayerTimingsDao = prayerTimingsDao,
        networkMonitor = networkMonitor
    )

}