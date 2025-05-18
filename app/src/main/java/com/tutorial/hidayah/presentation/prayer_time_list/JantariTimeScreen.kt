package com.tutorial.hidayah.presentation.prayer_time_list

import android.annotation.SuppressLint
import android.os.Build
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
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
import androidx.navigation.NavController
import com.tutorial.hidayah.R
import com.tutorial.hidayah.domain.model.PrayerTimings
import com.tutorial.hidayah.presentation.navigation.Screen
import com.tutorial.hidayah.presentation.screens.home.salahdata.SalahTimes
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale


@SuppressLint("NewApi")
@Composable
fun PrayerTimingScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: PrayerTimingsViewModel = hiltViewModel(),
) {
    val state = viewModel.state

    LaunchedEffect(state) {
        while (true) {
            delay(1000)
            viewModel.restTimeToNextPrayer()
        }
    }
    val defaultPrayerTime = remember {
        List(1) {
            SalahTimes(
                id = 0,
                fajr = "--:--", fajrCompleted = false,
                sunrise = "--:--", sunriseCompleted = false,
                dhuhr = "--:--", dhuhrCompleted = false,
                asr = "--:--", asrCompleted = false,
                maghrib = "--:--", maghribCompleted = false,
                isha = "--:--", ishaCompleted = false,
                date = LocalDate.now().toString()
            )
        }
    }
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        if (state.prayerTimings.isNotEmpty()) {

            val pagerState = rememberPagerState(
                initialPage = viewModel.jumpToday() - 1
            ) { state.prayerTimings.size }

            PrayerTimes(
                pagerState = pagerState,
                prayerTimes = state.prayerTimings,
                navController = navController,
                modifier = Modifier
            )

        } else {
            Box(
                modifier = Modifier
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                val timings = remember {
                    listOf(
                        "Fajr" to "--:--",
                        "Sunrise" to "--:--",
                        "Dhuhr" to "--:--",
                        "Asr" to "--:--",
                        "Sunset" to "--:--",
                        "Maghrib" to "--:--",
                        "Isha" to "--:--"
                    )
                }
                Column(
                    modifier = modifier.fillMaxWidth()
                ) {
                    timings.forEach { (name, time) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 2.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = name)
                            Text(text = time)
                        }
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PrayerTimes(
    pagerState: PagerState,
    prayerTimes: List<PrayerTimings>,
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: MandatoryPrayersViewModel = hiltViewModel()
) {
    Box(
        modifier = modifier,
        Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
        ) {
            PrayerTimeNavigator(
                pagerState = pagerState,
                prayerTodayDate = prayerTimes[pagerState.currentPage]
                    .date.format(DateTimeFormatter.ofPattern("dd MMM yyyy")),
                navController = navController,
                modifier = Modifier.padding(top = 12.dp)
            )
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                PrayerTimeItem(
                    prayerTimings = prayerTimes[page],
                    onPrayerStatusChange = {
//                        viewModel.updatePrayerStatus(it, )
                    },
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PrayerTimeItem(
    prayerTimings: PrayerTimings,
    onPrayerStatusChange : (String) -> Unit,
    viewModel: PrayerTimingsViewModel = hiltViewModel(),
) {
    val nextDateTime = viewModel.getNextPrayerTime()

    val timings = remember(prayerTimings) {
        listOf(
            "Fajr" to prayerTimings.fajr,
            "Sunrise" to prayerTimings.sunrise,
            "Dhuhr" to prayerTimings.dhuhr,
            "Asr" to prayerTimings.asr,
            "Sunset" to prayerTimings.sunset,
            "Maghrib" to prayerTimings.maghrib,
            "Isha" to prayerTimings.isha
        )
    }
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        timings.forEach { (name, time) ->
            val currentDateTime = LocalDateTime.of(prayerTimings.date, time)

            PrayerRow(
                label = name,
                time = time?.format(DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH))
                    ?.uppercase() ?: "00:00",
                isNextRowSelected = currentDateTime.isEqual(nextDateTime),
                onCheckedChange = { onPrayerStatusChange(it) },
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PrayerTimeNavigator(
    pagerState: PagerState,
    prayerTodayDate: String,
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: PrayerTimingsViewModel = hiltViewModel(),
) {
    val scope = rememberCoroutineScope()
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
                    ) { viewModel.onEvent(PrayerTimingsEvent.ScrollLeft, pagerState, scope) }
                    .padding(4.dp)
            )
            Text(
                text = prayerTodayDate,
                modifier = Modifier
                    .padding(4.dp)
                    .clickable {
                        navController.navigate(Screen.HomeScreens.CalendarScreen.hRoute)
                    }
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (pagerState.currentPage != viewModel.jumpToday() - 1) {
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
                            viewModel.onEvent(
                                PrayerTimingsEvent.ScrollToToday,
                                pagerState,
                                scope
                            )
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
                    ) { viewModel.onEvent(PrayerTimingsEvent.ScrollRight, pagerState, scope) }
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
    isChecked: Boolean = false,
    onCheckedChange: (String) -> Unit,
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

    val context = LocalContext.current
    fun unableToChange() {
        Toast.makeText(
            context, "Unable to record because $label is not started",
            Toast.LENGTH_SHORT
        ).show()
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
                modifier =  Modifier.clickable { onCheckedChange(label) } /*when {
                    isEnable && *//*time.isBefore(LocalTime.now())*//* false -> {

                    }

                    else -> Modifier.clickable { unableToChange() }
                }*/,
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