package com.tutorial.hidayah.data.mapper

import android.os.Build
import androidx.annotation.RequiresApi
import com.tutorial.hidayah.data.local.MandatoryPrayersEntity
import com.tutorial.hidayah.domain.model.MandatoryPrayers
import java.time.LocalDate
import java.time.format.DateTimeFormatter

// Extension function for mapping between data and domain
@RequiresApi(Build.VERSION_CODES.O)
fun MandatoryPrayersEntity.toDomain(): MandatoryPrayers {
    val parsedDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd MMM yyyy"))
    return MandatoryPrayers(
        parsedDate, isFajrPerform, isDhuhrPerform, isAsrPerform, isMaghribPerform, isIshaPerform
    )
}

@RequiresApi(Build.VERSION_CODES.O)
fun MandatoryPrayers.toEntity(): MandatoryPrayersEntity {
    val formattedDate = date.format(DateTimeFormatter.ofPattern("dd MMM yyyy"))
    return MandatoryPrayersEntity(
        formattedDate, isFajrPerform, isDhuhrPerform, isAsrPerform, isMaghribPerform, isIshaPerform
    )
}