package com.tutorial.hidayah.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class AyahItem(
    val ayahInJuzIndex: String,
    val ayahIndex: String,
    val hizbId: String,
    val id: String,
    val juzId: String,
    val page: String,
    val surahId: String,
    val text: String
)