package com.tutorial.hidayah.utils

import android.content.Context
import android.util.Log
import com.tutorial.hidayah.domain.model.AyahItem
import com.tutorial.hidayah.domain.model.JuzItem
import com.tutorial.hidayah.domain.model.SurahItem
import kotlinx.serialization.json.Json
import java.io.IOException

fun quranLoad(context: Context): List<SurahItem> {
    return try {
        val filePath = "db/Surah.json"
        if (context.assets.list("db")?.contains("Surah.json") == true) {
            val jsonString = context.assets.open(filePath).bufferedReader().use { it.readText() }
            Json.decodeFromString(jsonString)
        } else {
            Log.e("SurahLoader", "File $filePath does not exist.")
            emptyList()
        }
    } catch (e: IOException) {
        Log.e("SurahLoader", "Error loading JSON: ${e.message}")
        emptyList()
    }
}
fun ayahLoad(context: Context): List<AyahItem> {
        return try {
            val filePath = "db/Ayah.json"
            if (context.assets.list("db")?.contains("Ayah.json") == true) {
                val jsonString = context.assets.open(filePath).bufferedReader().use { it.readText() }
                Json.decodeFromString(jsonString)
            } else {
                Log.e("SurahLoader", "File $filePath does not exist.")
                emptyList()
            }
        } catch (e: IOException) {
            Log.e("SurahLoader", "Error loading JSON: ${e.message}")
            emptyList()
        }
}
fun juzLoad(context: Context): List<JuzItem> {
        return try {
            val filePath = "db/Juz.json"
            if (context.assets.list("db")?.contains("Juz.json") == true) {
                val jsonString = context.assets.open(filePath).bufferedReader().use { it.readText() }
                Json.decodeFromString(jsonString)
            } else {
                Log.e("JuzLoader", "File $filePath does not exist.")
                emptyList()
            }
        } catch (e: IOException) {
            Log.e("JuzLoader", "Error loading JSON: ${e.message}")
            emptyList()
        }
}

