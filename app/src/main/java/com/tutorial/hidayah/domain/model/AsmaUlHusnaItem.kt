package com.tutorial.hidayah.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class AsmaUlHusnaItem(
    val meaning: String,
    val name: String,
    val number: Int,
    val transliteration: String,
    val hindiMeaning: String,
    val hindiTransliteration: String,
)