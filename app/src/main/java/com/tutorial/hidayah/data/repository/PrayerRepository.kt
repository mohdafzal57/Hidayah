package com.tutorial.hidayah.data.repository

import com.tutorial.hidayah.data.local.PrayerStatusDao
import com.tutorial.hidayah.data.local.PrayerStatusEntity
import com.tutorial.hidayah.data.local.PrayerTimingsDao
import com.tutorial.hidayah.data.local.PrayerTimingsEntity
import com.tutorial.hidayah.data.mapper.toPrayerTimingsEntity
import com.tutorial.hidayah.data.mapper.toPrayerDay
import com.tutorial.hidayah.data.remote.NetworkMonitor
import com.tutorial.hidayah.data.remote.PrayerTimingsApi
import com.tutorial.hidayah.data.remote.dto.PrayerData
import com.tutorial.hidayah.domain.model.PrayerDay
import com.tutorial.hidayah.domain.model.PrayerName
import com.tutorial.hidayah.domain.model.PrayerTime
import com.tutorial.hidayah.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class PrayerRepository @Inject constructor(
    private val api: PrayerTimingsApi,
    private val prayerStatusDao: PrayerStatusDao,
    private val prayerTimingsDao: PrayerTimingsDao,
    private val networkMonitor: NetworkMonitor,
) {
    fun getPrayerTimings(
        year: Int,
        month: Int,
        country: String,
        city: String,
        method: Int
    ): Flow<Resource<List<PrayerDay>>> = flow {
        emit(Resource.Loading(true))

        val isNetworkAvailable = networkMonitor.isCurrentlyConnected()

        if (isNetworkAvailable) {
            val networkData = try {
                val response = api.getPrayerTimings(year, month, country, city, method)
                response.body()?.data
            } catch (e: IOException) {
                emit(Resource.Error("Network error: ${e.message}"))
                null
            } catch (e: HttpException) {
                emit(Resource.Error("Server error: ${e.message}"))
                null
            } catch (e: Exception) {
                emit(Resource.Error("Unexpected error: ${e.message}"))
                null
            }

            if (networkData == null) {
                emit(Resource.Error("Failed to load network data"))
                return@flow
            }

            val timings = networkData.map { it.toPrayerTimingsEntity() }

            prayerTimingsDao.clearPrayerTimings()
            prayerTimingsDao.insertPrayerTimings(timings)

            emitAll(
                prayerStatusDao.observeAllPrayerStatuses()
                    .map { statusEntities ->
                        val mapped = networkData.map { dto ->
                            val localStatus = statusEntities.find { it.date == dto.date.readable }
                                ?: PrayerStatusEntity(date = dto.date.readable)
                            dto.toPrayerDay(localStatus)
                        }
                        Resource.Success(mapped)
                    }
                    .catch { e ->
                        emit(Resource.Error("Database error: ${e.message}"))
                    }
            )

        } else {
            val localPrayerTimings = prayerTimingsDao.getPrayerTimings()
            if (localPrayerTimings.isEmpty()) {
                emit(Resource.Error("No data available"))
                return@flow
            }

            emitAll(
                prayerStatusDao.observeAllPrayerStatuses()
                    .map { statusEntities ->
                        val mapped = localPrayerTimings.map { prayerTimings ->
                            val localStatus = statusEntities.find { it.date == prayerTimings.date }
                                ?: PrayerStatusEntity(date = prayerTimings.date)
                            prayerTimings.toPrayerDay(localStatus)
                        }
                        Resource.Success(mapped)
                    }
                    .catch { e ->
                        emit(Resource.Error("Database error: ${e.message}"))
                    }
            )
        }
    }

    suspend fun flagPrayer(date: String, prayer: PrayerName, isPerformed: Boolean) {
        val current = prayerStatusDao.getPrayerStatusForDate(date)
            ?: PrayerStatusEntity(date = date)

        val updated = when (prayer) {
            PrayerName.FAJR -> current.copy(isFajrPerformed = isPerformed)
            PrayerName.ZOHR -> current.copy(isDhuhrPerformed = isPerformed)
            PrayerName.ASR -> current.copy(isAsrPerformed = isPerformed)
            PrayerName.MAGHRIB -> current.copy(isMaghribPerformed = isPerformed)
            PrayerName.ISHA -> current.copy(isIshaPerformed = isPerformed)
            PrayerName.SUNRISE -> current
            PrayerName.SUNSET -> current
        }

        prayerStatusDao.upsertPrayerStatus(updated)
    }
}
