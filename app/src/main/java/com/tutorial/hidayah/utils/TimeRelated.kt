package com.tutorial.hidayah.utils

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.tutorial.hidayah.domain.model.PrayerTime
import com.tutorial.hidayah.presentation.prayer_time_list.PrayerTimingsState
import com.tutorial.hidayah.presentation.prayer_time_list.TAG
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.chrono.HijrahDate
import java.time.format.DateTimeFormatter
import java.util.Locale

fun getHijrahDate(): String {
    val hijrahDate = HijrahDate.now()
    val formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy G")
    return formatter.format(hijrahDate)
}
@RequiresApi(Build.VERSION_CODES.O)
fun isTimePassed(dateStr: String, timeStr: String): Boolean {
    return try {
        // 🔹 Extract and clean parts
        val cleanTime = timeStr.replace(Regex("\\(.*?\\)"), "").trim() // remove (UTC), (IST), etc.
        val zoneId = when {
            timeStr.contains("UTC", ignoreCase = true) -> ZoneId.of("UTC")
            timeStr.contains("IST", ignoreCase = true) -> ZoneId.of("Asia/Kolkata")
            else -> ZoneId.systemDefault() // fallback
        }

        val prayerDate = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE)
        val prayerTime = LocalTime.parse(cleanTime, DateTimeFormatter.ofPattern("HH:mm"))

        val prayerDateTime = ZonedDateTime.of(prayerDate, prayerTime, zoneId)
        val currentDateTime = ZonedDateTime.now(zoneId)

        currentDateTime.isAfter(prayerDateTime)
    } catch (e: Exception) {
        Log.e("isTimePassed", "Failed to parse date/time: $dateStr $timeStr", e)
        false // Fallback to false if parsing fails
    }
}

fun toHumanReadableTime(input: String): String {
    return try {
        // 🔹 Extract and clean parts
        val cleanTime = input.replace(Regex("\\(.*?\\)"), "").trim() // remove (UTC), (IST), etc.
        val zoneId = when {
            input.contains("UTC", ignoreCase = true) -> ZoneId.of("UTC")
            input.contains("IST", ignoreCase = true) -> ZoneId.of("Asia/Kolkata")
            else -> ZoneId.systemDefault() // fallback
        }

        // 🔹 Parse input time
        val parsedLocalTime = LocalTime.parse(cleanTime, DateTimeFormatter.ofPattern("HH:mm"))

        // 🔹 Create ZonedDateTime using detected zone
        val zoned = ZonedDateTime.of(LocalDate.now(), parsedLocalTime, zoneId)

        // 🔹 Convert to system’s local timezone
        val localZoned = zoned.withZoneSameInstant(ZoneId.systemDefault())

        // 🔹 Format into human-readable 12-hour format
        localZoned.format(DateTimeFormatter.ofPattern("hh:mm a", Locale.getDefault()))
    } catch (e: Exception) {
        input // fallback if parsing fails
    }
}

fun hasDateTimePassed(dateString: String, timeString: String): Boolean {
    // Example inputs:
    // dateString = "24 Oct 2025"
    // timeString = "04:53 (IST)"
    if (timeString.contains("--")) return false

    // Clean the time string by removing "(IST)"
    val cleanTime = timeString.replace("(IST)", "").trim()

    // Combine date and time into a single string
    val dateTimeString = "$dateString $cleanTime"

    // Define formatter for "dd MMM yyyy HH:mm"
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm", Locale.ENGLISH)

    // Parse as LocalDateTime (no timezone yet)
    val localDateTime = LocalDateTime.parse(dateTimeString, formatter)

    // Attach IST timezone (Asia/Kolkata)
    val istZone = ZoneId.of("Asia/Kolkata")
    val zonedDateTime = localDateTime.atZone(istZone)

    // Get current time in IST
    val nowInIST = ZonedDateTime.now(istZone)

    // Compare: true if the given date-time has already passed
    return zonedDateTime.isBefore(nowInIST)
}

fun findNextPrayer(state: PrayerTimingsState): PrayerTime? {
    if (state.days[0].prayers[0].time.contains("--")) return null

    val zone = ZoneId.of("Asia/Kolkata")
    val now = ZonedDateTime.now(zone)

    val dateFormatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)
    val timeFormatter = DateTimeFormatter.ofPattern("HH:mm '(IST)'", Locale.ENGLISH)

    // Flatten all prayers into a list of (PrayerTime, ZonedDateTime)
    val allPrayers = state.days.flatMap { day ->
        val date = try {
            LocalDate.parse(day.date, dateFormatter)
        } catch (e: Exception) {
            null
        }

        if (date != null) {
            day.prayers.mapNotNull { prayer ->
                try {
                    val localTime = LocalTime.parse(prayer.time, timeFormatter)
                    val dateTime = ZonedDateTime.of(date, localTime, zone)
                    prayer to dateTime
                } catch (e: Exception) {
                    null
                }
            }
        } else emptyList()
    }

    // Sort all prayers by time (important if API is unsorted)
    val sortedPrayers = allPrayers.sortedBy { it.second }

    // Find the *first* prayer whose time is after current time
    return sortedPrayers.firstOrNull { (_, prayerDateTime) ->
        prayerDateTime.isAfter(now)
    }?.first
}