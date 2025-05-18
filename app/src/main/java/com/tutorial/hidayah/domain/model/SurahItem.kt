package com.tutorial.hidayah.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class SurahItem(
    val ayahCount: String,
    val ayahIndex: String,
    val id: String,
    val jumpAyahId: String,
    val mecca: String,
    val name: String,
    val nameTranslate: String,
    val page: String,
    val surahId: String,
    val type: String
)