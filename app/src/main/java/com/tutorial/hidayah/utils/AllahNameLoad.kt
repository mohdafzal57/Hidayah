package com.tutorial.hidayah.utils

import android.content.Context
import android.util.Log
import com.tutorial.hidayah.domain.model.AsmaUlHusnaItem
import kotlinx.serialization.json.Json
import java.io.IOException

fun allahNameLoad(context: Context): List<AsmaUlHusnaItem> {
    return try {
        val filePath = "db/99_names.json"
        if (context.assets.list("db")?.contains("99_names.json") == true) {
            val jsonString = context.assets.open(filePath).bufferedReader().use { it.readText() }
            val json = Json { ignoreUnknownKeys = true }
            json.decodeFromString(jsonString)
        } else {
            Log.e("99_namesLoader", "File $filePath does not exist.")
            emptyList()
        }
    } catch (e: IOException) {
        Log.e("99_namesLoader", "Error loading JSON: ${e.message}")
        emptyList()
    }
}