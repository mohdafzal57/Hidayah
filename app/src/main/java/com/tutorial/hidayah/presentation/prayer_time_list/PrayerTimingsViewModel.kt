package com.tutorial.hidayah.presentation.prayer_time_list

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tutorial.hidayah.data.repository.PrayerRepository
import com.tutorial.hidayah.domain.model.PrayerDay
import com.tutorial.hidayah.domain.model.PrayerName
import com.tutorial.hidayah.domain.model.PrayerTime
import com.tutorial.hidayah.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.nio.file.Files.find
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import javax.inject.Inject
import kotlin.time.Duration.Companion.seconds

const val TAG = "PrayerTimingsViewModel"

@HiltViewModel
class PrayerTimingsViewModel @Inject constructor(
    private val repository: PrayerRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(PrayerTimingsState())
    val state = _state.asStateFlow()

    fun onEvent(event: PrayerTimingsEvent) {
        when (event) {
            is PrayerTimingsEvent.LoadTimings -> loadTimings()
            is PrayerTimingsEvent.FlagPrayer -> flagPrayer(
                event.date,
                event.prayerName,
                event.isPerformed
            )
        }
    }

    init {
        loadTimings()
    }

    private fun loadTimings() {
        viewModelScope.launch {
            repository.getPrayerTimings(
                year = LocalDate.now().year, month = LocalDate.now().month.value,"India", "Lucknow", 23)
                .collect { result ->
                when (result) {
                    is Resource.Loading -> _state.update { it.copy(isLoading = true) }
                    is Resource.Success -> _state.update {
                        it.copy(isLoading = false, days = result.data ?: emptyList())
                    }
                    is Resource.Error -> _state.update {
                        it.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }
    }

    private fun flagPrayer(date: String, prayerName: PrayerName, isPerformed: Boolean) {
        viewModelScope.launch {
            repository.flagPrayer(date, prayerName, isPerformed)
        }
    }

    var nextPrayerTimeAndName: Pair<String, LocalTime> = Pair("", LocalTime.now())

    private val _restTime = MutableStateFlow("00:00:00")
    val restTime: StateFlow<String> get() = _restTime.asStateFlow()

    @RequiresApi(Build.VERSION_CODES.O)
    fun restTimeToNextPrayer() {
        val duration = Duration.between(LocalDateTime.now(), getNextPrayerTime())
        val seconds = duration.seconds.seconds
        _restTime.update { seconds.toString() }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getNextPrayerTime(): LocalDateTime {
//        if (state.prayerTimings.isNotEmpty()) {
//            val currentDate = LocalDate.now()
//            val currentPrayerTimings = state.prayerTimings.find { it.date == currentDate }
//
//            val current = LocalTime.now()
//            var nextPrayer = currentPrayerTimings?.getTimes()?.firstOrNull { it.isAfter(current) }
//            val prayerIndex = currentPrayerTimings?.getTimes()?.indexOf(nextPrayer) ?: 0
//            nextPrayerTimeAndName = if (prayerIndex != -1){
//                Pair(currentPrayerTimings?.getNames()?.get(prayerIndex) ?: "Fajr",
//                    current)
//            } else {
//                Pair("Fajr",current)
//            }
//            return if (nextPrayer != null) {
//                LocalDateTime.of(currentDate, nextPrayer)
//            } else {
//                nextPrayer = state.prayerTimings
//                    .find { it.date == currentDate.plusDays(1) }?.fajr ?: LocalTime.now()
//                LocalDateTime.of(currentDate.plusDays(1), nextPrayer)
//            }
//        }
        return LocalDateTime.now()
    }
}

/*
*  PrayerTimingsEvent.ScrollLeft -> {
                    scope.launch {
                        if (!pagerState.isScrollInProgress) {
                            pagerState.animateScrollToPage(pagerState.currentPage - 1)
                        }
                    }
                }

                PrayerTimingsEvent.ScrollRight -> {
                    scope.launch {
                        if (!pagerState.isScrollInProgress) {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                }

                PrayerTimingsEvent.ScrollToToday -> {
                    scope.launch {
                        pagerState.animateScrollToPage(jumpToday() - 1)
                    }
                }

                PrayerTimingsEvent.togglePrayerStatus -> {}*/

//import android.os.Build
//import androidx.annotation.RequiresApi
//import androidx.compose.foundation.pager.PagerState
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.setValue
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.tutorial.hidayah.domain.repository.PrayerTimingsRepository
//import com.tutorial.hidayah.domain.usecase.GetPrayerStatusByDateUseCase
//import com.tutorial.hidayah.domain.usecase.InsertPrayerStatusesUseCase
//import com.tutorial.hidayah.utils.Resource
//import dagger.hilt.android.lifecycle.HiltViewModel
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.StateFlow
//import kotlinx.coroutines.flow.asStateFlow
//import kotlinx.coroutines.flow.update
//import kotlinx.coroutines.launch
//import java.time.Duration
//import java.time.LocalDate
//import java.time.LocalDateTime
//import java.time.LocalTime
//import javax.inject.Inject
//import kotlin.time.Duration.Companion.seconds
//
//@HiltViewModel
//class PrayerTimingsViewModel @Inject constructor(
//    private val repository: PrayerTimingsRepository,
//    private val getPrayerStatusByDateUseCase: GetPrayerStatusByDateUseCase,
//    private val insertPrayerStatusesUseCase: InsertPrayerStatusesUseCase,
//) : ViewModel() {
//
////    private val _uiState = MutableStateFlow(PrayerTimingsState())
////    val state = _uiState.asStateFlow()
//
//    var state by mutableStateOf(PrayerTimingsState())
//        private set
//
//
//
//    var nextPrayerTimeAndName: Pair<String, LocalTime> = Pair("", LocalTime.now())
//
//    init {
//        getPrayerTimings()
//        viewModelScope.launch {
//            getPrayerStatusByDateUseCase()
//        }
//    }
//
//    private val _restTime = MutableStateFlow("00:00:00")
//    val restTime: StateFlow<String> get() = _restTime.asStateFlow()
//
//    @RequiresApi(Build.VERSION_CODES.O)
//    fun restTimeToNextPrayer() {
//        val duration = Duration.between(LocalDateTime.now(), getNextPrayerTime())
//        val seconds = duration.seconds.seconds
//        _restTime.update { seconds.toString() }
//    }
//
//    private fun getPrayerTimings(
//        year: Int = 2025,
//        month: Int = 2,
//        country: String = "India",
//        city: String = "Lucknow",
//        method: Int = 23,
//    ) {
//        viewModelScope.launch {
//            val currentDate = LocalDate.now()
//            val currentMonth = currentDate.month.value
//            val currentYear = currentDate.year
//            repository.getPrayerTimings(currentYear, currentMonth, country, city, method)
//                .collect { result ->
//                    when (result) {
//                        is Resource.Success -> {
//                            result.data?.let { times ->
//                                state = state.copy(prayerTimings = times)
//                            }
//                        }
//
//                        is Resource.Loading -> {
//                            state = state.copy(isLoading = result.isLoading)
//                        }
//
//                        is Resource.Error -> Unit
//                    }
//                }
//        }
//    }
//
//
//
//    fun onEvent(event: PrayerTimingsEvent) {
//        viewModelScope.launch {
//            when (event) {
//                PrayerTimingsEvent.ScrollLeft -> {
//                    scope.launch {
//                        if (!pagerState.isScrollInProgress) {
//                            pagerState.animateScrollToPage(pagerState.currentPage - 1)
//                        }
//                    }
//                }
//
//                PrayerTimingsEvent.ScrollRight -> {
//                    scope.launch {
//                        if (!pagerState.isScrollInProgress) {
//                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
//                        }
//                    }
//                }
//
//                PrayerTimingsEvent.ScrollToToday -> {
//                    scope.launch {
//                        pagerState.animateScrollToPage(jumpToday() - 1)
//                    }
//                }
//
//                PrayerTimingsEvent.togglePrayerStatus -> {}
//            }
//        }
//    }
//
//
//    @RequiresApi(Build.VERSION_CODES.O)
//    fun jumpToday(): Int {
//        if (state.prayerTimings.isNotEmpty()) {
//            val currentDate = LocalDate.now()
//            val prayerDate = state.prayerTimings.find { it.date.isEqual(currentDate) }?.date
//            val day = prayerDate?.dayOfMonth ?: 10
//            return day
//        }
//        return 10
//    }
//
//    @RequiresApi(Build.VERSION_CODES.O)
//    fun getNextPrayerTime(): LocalDateTime {
//        if (state.prayerTimings.isNotEmpty()) {
//            val currentDate = LocalDate.now()
//            val currentPrayerTimings = state.prayerTimings.find { it.date == currentDate }
//
//            val current = LocalTime.now()
//            var nextPrayer = currentPrayerTimings?.getTimes()?.firstOrNull { it.isAfter(current) }
//            val prayerIndex = currentPrayerTimings?.getTimes()?.indexOf(nextPrayer) ?: 0
//            nextPrayerTimeAndName = if (prayerIndex != -1){
//                Pair(currentPrayerTimings?.getNames()?.get(prayerIndex) ?: "Fajr",
//                    current)
//            } else {
//                Pair("Fajr",current)
//            }
//            return if (nextPrayer != null) {
//                LocalDateTime.of(currentDate, nextPrayer)
//            } else {
//                nextPrayer = state.prayerTimings
//                    .find { it.date == currentDate.plusDays(1) }?.fajr ?: LocalTime.now()
//                LocalDateTime.of(currentDate.plusDays(1), nextPrayer)
//            }
//        }
//        return LocalDateTime.now()
//    }
//}