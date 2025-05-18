package com.tutorial.hidayah.data.remote

import com.tutorial.hidayah.data.remote.dto.PrayerTimingsResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PrayerTimingsApi {

    @GET("calendarByCity/{year}/{month}")
    suspend fun getPrayerTimings(
        @Path("year") year: Int,
        @Path("month") month: Int,
        @Query("country") country: String,
        @Query("city") city: String,
        @Query("method") method: Int
    ): Response<PrayerTimingsResponse>

    companion object {
        const val BASE_URL = "https://api.aladhan.com/v1/"
    }
}