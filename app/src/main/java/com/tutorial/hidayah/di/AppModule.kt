package com.tutorial.hidayah.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.tutorial.hidayah.data.local.AppDatabase
import com.tutorial.hidayah.data.local.MandatoryPrayersDao
import com.tutorial.hidayah.data.remote.PrayerTimingsApi
import com.tutorial.hidayah.data.repository.MandatoryPrayersRepositoryImpl
import com.tutorial.hidayah.domain.repository.MandatoryPrayersRepository
import com.tutorial.hidayah.domain.usecase.GetPrayerStatusByDateUseCase
import com.tutorial.hidayah.domain.usecase.GetPrayerStatusesUseCase
import com.tutorial.hidayah.domain.usecase.InsertPrayerStatusesUseCase
import com.tutorial.hidayah.domain.usecase.UpdatePrayerStatusUseCase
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
    fun provideMandatoryPrayersDao(database: AppDatabase) = database.mandatoryPrayersDao()

    @Provides
    fun provideRepository(dao: MandatoryPrayersDao): MandatoryPrayersRepository {
        return MandatoryPrayersRepositoryImpl(dao)
    }


    @Singleton
    @Provides
    fun provideGetPrayerStatusByDateUseCase(repository: MandatoryPrayersRepository): GetPrayerStatusByDateUseCase {
        return GetPrayerStatusByDateUseCase(repository)
    }

    @Singleton
    @Provides
    fun provideGetPrayerStatusesUseCase(repository: MandatoryPrayersRepository): GetPrayerStatusesUseCase {
        return GetPrayerStatusesUseCase(repository)
    }

    @Singleton
    @Provides
    fun provideInsertPrayerStatusesUseCase(repository: MandatoryPrayersRepository): InsertPrayerStatusesUseCase {
        return InsertPrayerStatusesUseCase(repository)
    }

    @Singleton
    @Provides
    fun provideUpdatePrayerStatusUseCase(repository: MandatoryPrayersRepository): UpdatePrayerStatusUseCase {
        return UpdatePrayerStatusUseCase(repository)
    }
}