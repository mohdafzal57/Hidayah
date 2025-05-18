package com.tutorial.hidayah.data.repository

import android.content.Context
import android.net.ConnectivityManager
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.room.withTransaction
import com.tutorial.hidayah.data.local.AppDatabase
import com.tutorial.hidayah.data.mapper.toPrayerTimings
import com.tutorial.hidayah.data.mapper.toPrayerTimingsEntity
import com.tutorial.hidayah.data.remote.PrayerTimingsApi
import com.tutorial.hidayah.domain.model.PrayerTimings
import com.tutorial.hidayah.domain.repository.PrayerTimingsRepository
import com.tutorial.hidayah.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PrayerTimingsRepositoryImpl @Inject constructor(
    private val api: PrayerTimingsApi,
    private val db: AppDatabase,
    private val context: Context,
) : PrayerTimingsRepository {
    private val prayerTimingsDao = db.prayerTimingsDao
    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun getPrayerTimings(
        year: Int,
        month: Int,
        country: String,
        city: String,
        method: Int,
    ): Flow<Resource<List<PrayerTimings>>> {
        return flow<Resource<List<PrayerTimings>>> {
            emit(Resource.Loading(true))
            val startTime = System.currentTimeMillis()
            if (isInternetAvailable(context)) {
                val remoteFeching = System.currentTimeMillis()
                val remotePrayerTimings = try {
                    val response = api.getPrayerTimings(
                        year = year,
                        month = month,
                        country = country,
                        city = city,
                        method = method
                    )
                    println("remote calling ${System.currentTimeMillis() - remoteFeching}")
                    response.body()?.data
                } catch (e: IOException) {
                    e.printStackTrace()
                    emit(Resource.Error("Couldn't load prayer-times"))
                    null
                } catch (e: HttpException) {
                    e.printStackTrace()
                    emit(Resource.Error("Couldn't load prayer-times"))
                    null
                }
                println("API call time: ${System.currentTimeMillis() - startTime}ms")
                remotePrayerTimings?.let { times ->
                    val newTimes = times.map {
                        it.timings.toPrayerTimingsEntity(it.date.readable)
                    }
                    val dbStartTime = System.currentTimeMillis()
                    db.withTransaction {
                        prayerTimingsDao.clearPrayerTimings()
                        prayerTimingsDao.insertPrayerTimings(newTimes)
                    }
                    println("DB insert time: ${System.currentTimeMillis() - dbStartTime}ms")
                    emit(
                        Resource.Success(
                        prayerTimingsDao.getPrayerTimings().map { it.toPrayerTimings() }
                    ))
                    emit(Resource.Loading(false))
                }
            } else {
                val localPrayerTimings = prayerTimingsDao.getPrayerTimings()
                val isDbEmpty = localPrayerTimings.isEmpty()
                if (isDbEmpty) {
                    emit(Resource.Loading(false))
                    return@flow
                }
                emit(
                    Resource.Success(
                    localPrayerTimings
                        .map { it.toPrayerTimings() }
                ))
                emit(Resource.Loading(false))
            }
        }.flowOn(Dispatchers.IO)
    }

    private fun isInternetAvailable(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val networkInfo = connectivityManager.activeNetworkInfo
        return networkInfo != null && networkInfo.isConnected
    }


}