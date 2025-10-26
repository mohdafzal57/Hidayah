package com.tutorial.hidayah.presentation.prayer_time_list

import android.annotation.SuppressLint
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.tutorial.hidayah.R
import com.tutorial.hidayah.domain.model.PrayerDay
import com.tutorial.hidayah.domain.model.PrayerName
import com.tutorial.hidayah.domain.model.PrayerTime
import com.tutorial.hidayah.domain.model.PrayerTimings
import com.tutorial.hidayah.presentation.navigation.Screen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.chrono.HijrahDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@SuppressLint("NewApi")
@Composable
fun PrayerTimingScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: PrayerTimingsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    val state = if (uiState.isLoading) {
        PrayerTimingsState(
            days = listOf(
                PrayerDay(
                    date = "2025-10-01",
                    prayers = listOf(
                        PrayerTime(PrayerName.FAJR, "--:--", false),
                        PrayerTime(PrayerName.SUNRISE, "--:--", false),
                        PrayerTime(PrayerName.ZOHR, "--:--", false),
                        PrayerTime(PrayerName.ASR, "--:--", false),
                        PrayerTime(PrayerName.SUNSET, "--:--", false),
                        PrayerTime(PrayerName.MAGHRIB, "--:--", false),
                        PrayerTime(PrayerName.ISHA, "--:--", false)
                    )
                )
            )
        )
    } else {
        uiState
    }

//    LaunchedEffect(state) {
//        while (true) {
//            delay(1000)
//            viewModel.restTimeToNextPrayer()
//        }
//    }

    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val pagerState = rememberPagerState(
            initialPage = LocalDate.now().dayOfMonth,
            pageCount = { state.days.size }
        )
        LaunchedEffect(state.days.size) {
            if (state.days.isNotEmpty()) {
                pagerState.scrollToPage(
                    (LocalDate.now().dayOfMonth - 1)
                        .coerceIn(0, state.days.lastIndex)
                )
            }
        }
        PrayerTimes(
            pagerState = pagerState,
            prayerDays = state.days,
            navController = navController,
            onEvent = viewModel::onEvent
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PrayerTimes(
    pagerState: PagerState,
    prayerDays: List<PrayerDay>,
    navController: NavController,
    onEvent: (PrayerTimingsEvent) -> Unit,
) {
    Box(
        modifier = Modifier,
        Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
        ) {
            PrayerTimeNavigator(
                pagerState = pagerState,
                navController = navController,
                prayerDays = prayerDays,
                modifier = Modifier.padding(top = 12.dp),
            )
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                val day = prayerDays[page]
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                ) {
                    items(day.prayers.size) { index ->
                        val prayer = day.prayers[index]
                        PrayerRow(
                            label = prayer.name.value,
                            time = toHumanReadableTime(prayer.time),
                            isNextRowSelected = false,
                            isTimePassed = false, //isTimePassed(day.date, prayer.time),
                            isChecked = prayer.isPerformed,
                            onCheckedChange = {
                                onEvent(
                                    PrayerTimingsEvent.FlagPrayer(
                                        day.date,
                                        prayer.name,
                                        it
                                    )
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
private fun isTimePassed(dateStr: String, timeStr: String): Boolean {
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

fun getHijrahDate(): String {
    val hijrahDate = HijrahDate.now()
    val formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy G")
    return formatter.format(hijrahDate)
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PrayerTimeNavigator(
    pagerState: PagerState,
    navController: NavController,
    modifier: Modifier = Modifier,
    prayerDays: List<PrayerDay>,
) {
    val scope = rememberCoroutineScope()
    val hijriDate = if (prayerDays.size > 1) {
        prayerDays[pagerState.currentPage].date
    } else {
        getHijrahDate()
    }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.AutoMirrored.Default.KeyboardArrowLeft,
                null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .size(28.dp)
                    .background(
                        MaterialTheme.colorScheme.background.copy(0.8f),
                        RoundedCornerShape(8.dp)
                    )
                    .clickable(
                        interactionSource = null,
                        indication = null
                    ) {
                        scope.launch {
                            if (!pagerState.isScrollInProgress) {
                                pagerState.animateScrollToPage(pagerState.currentPage - 1)
                            }
                        }
                    }
                    .padding(4.dp)
            )
            Text(
                text = hijriDate,
                modifier = Modifier
                    .padding(4.dp)
                    .clickable {
                        navController.navigate(Screen.HomeScreens.CalendarScreen.hRoute)
                    }
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (pagerState.currentPage != LocalDate.now().dayOfMonth - 1) {
                Text(
                    "Today", fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .background(
                            MaterialTheme.colorScheme.background.copy(0.8f),
                            RoundedCornerShape(10.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                        .clickable(
                            interactionSource = null,
                            indication = null
                        ) {
                            scope.launch {
                                pagerState.animateScrollToPage(LocalDate.now().dayOfMonth - 1)
                            }
                        },
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            Icon(
                Icons.AutoMirrored.Default.KeyboardArrowRight,
                null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .size(28.dp)
                    .background(
                        MaterialTheme.colorScheme.background.copy(0.8f),
                        RoundedCornerShape(8.dp)
                    )
                    .clickable(
                        interactionSource = null,
                        indication = null
                    ) {
                        scope.launch {
                            if (!pagerState.isScrollInProgress) {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        }
                    }
                    .padding(4.dp)
            )
        }
    }
}


@Composable
fun PrayerRow(
    label: String,
    time: String,
    isNextRowSelected: Boolean,
    isTimePassed: Boolean,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    val isEnable = remember(label) { label !in listOf("Sunrise", "Sunset") }
    val checkBoxColor by rememberUpdatedState(
        if (isChecked) {
            Color(0xFF19A5AC)
        } else if (!isEnable) {
            MaterialTheme.colorScheme.surface
        } else MaterialTheme.colorScheme.background
    )

    val borderColor by rememberUpdatedState(
        if (isEnable) {
            MaterialTheme.colorScheme.primary
        } else MaterialTheme.colorScheme.surface
    )

    val rowColor = if (isNextRowSelected) {
        MaterialTheme.colorScheme.primary.copy(0.17f)
    } else {
        Color.Transparent
    }

    var showToast by remember { mutableStateOf(false) }
    val context = LocalContext.current

    LaunchedEffect(showToast) {
        if (showToast) {
            Toast.makeText(
                context, "Unable to record because $label is not started",
                Toast.LENGTH_SHORT
            ).show()
            showToast = !showToast
        }
    }

    Row(
        modifier = Modifier
            .padding(horizontal = 12.dp)
            .background(rowColor, RoundedCornerShape(10.dp))
            .border(1.dp, rowColor, RoundedCornerShape(10.dp))
            .fillMaxWidth()
            .padding(vertical = 11.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            label,
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 18.sp
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(time, color = MaterialTheme.colorScheme.onBackground)
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier.clickable {
                    if (isEnable && !isTimePassed) {
                        onCheckedChange(!isChecked)
                    } else if (isTimePassed) {
                        showToast = true
                    }
                },
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(19.dp)
                        .border(1.dp, borderColor.copy(0.4f), RoundedCornerShape(6.dp))
                        .clip(RoundedCornerShape(6.dp))
                        .background(checkBoxColor)
                )
                if (isChecked) {
                    Image(
                        painter = painterResource(R.drawable.check_icon),
                        contentDescription = "Check",
                        modifier = Modifier.size(10.dp),
                        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.surface)
                    )
                }
            }
        }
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
