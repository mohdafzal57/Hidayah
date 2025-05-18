package com.tutorial.hidayah.presentation.prayer_time_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tutorial.hidayah.domain.model.MandatoryPrayers
import com.tutorial.hidayah.domain.usecase.GetPrayerStatusByDateUseCase
import com.tutorial.hidayah.domain.usecase.GetPrayerStatusesUseCase
import com.tutorial.hidayah.domain.usecase.InsertPrayerStatusesUseCase
import com.tutorial.hidayah.domain.usecase.UpdatePrayerStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MandatoryPrayersViewModel @Inject constructor(
    private val getPrayerStatusesUseCase: GetPrayerStatusesUseCase,
    private val getPrayerStatusByDateUseCase: GetPrayerStatusByDateUseCase,
    private val insertPrayerStatusesUseCase: InsertPrayerStatusesUseCase,
    private val updatePrayerStatusUseCase: UpdatePrayerStatusUseCase
) : ViewModel() {

    private val _prayers = MutableStateFlow<List<MandatoryPrayers>>(emptyList())
    val prayers: StateFlow<List<MandatoryPrayers>> get() = _prayers


    init {
        viewModelScope.launch {
            getPrayerStatusesUseCase().collect { _prayers.value = it }
            println("prayers: " + prayers.value)
        }
    }



    fun updatePrayerStatus(prayer: MandatoryPrayers, name: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val updatedPrayerStatus = when (name.lowercase()) {
                "fajr" -> prayer.copy(isFajrPerform = !prayer.isFajrPerform)
                "dhuhr" -> prayer.copy(isDhuhrPerform = !prayer.isDhuhrPerform)
                "asr" -> prayer.copy(isAsrPerform = !prayer.isAsrPerform)
                "maghrib" -> prayer.copy(isMaghribPerform = !prayer.isMaghribPerform)
                "isha" -> prayer.copy(isIshaPerform = !prayer.isIshaPerform)
                else -> prayer
            }
            updatePrayerStatusUseCase(updatedPrayerStatus)
        }
    }
}
