package com.tutorial.hidayah.utils

import android.content.Context

fun parseHijrahFromAssets(context: Context): Map<Int, List<Int>> {
    val assetManager = context.assets
    val filePath = "calendar/calendar-islamic.properties" // Path inside assets folder

    val fileContent = assetManager.open(filePath).bufferedReader().use { it.readText() }

    return parseHijrahData(fileContent) // Use your existing function
}


fun parseHijrahData(data: String): Map<Int, List<Int>> {
    val calendarData = mutableMapOf<Int, List<Int>>()
    val lines = data.lines()

    for (line in lines) {
        if (line.matches(Regex("^\\d{4}=.*$"))) { // Match lines like "1300=30 29 30 ..."
            val parts = line.split("=")
            val year = parts[0].toInt()
            val months = parts[1].trim().split(" ").map { it.toInt() }
            calendarData[year] = months
        }
    }
    return calendarData
}

fun getHijriStartDayIndex(hijriYear: Int, hijriMonth: Int,  hijriMonthDaysByYear: Map<Int, List<Int>>): Int? {
    if (hijriYear !in hijriMonthDaysByYear) return null // If year not found

    // Calculate total days from 1300 AH to hijriYear
    var totalDays = 0
    for (year in 1300 until hijriYear) {
        totalDays += hijriMonthDaysByYear[year]?.sum() ?: 0
    }

    // Add days for months in the current year up to the selected month
    totalDays += hijriMonthDaysByYear[hijriYear]?.take(hijriMonth - 1)?.sum() ?: 0

    // Compute day of the week using modulo 7
    return (totalDays) % 7
}