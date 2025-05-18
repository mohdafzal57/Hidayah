package com.tutorial.hidayah.presentation.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tutorial.hidayah.utils.getHijriStartDayIndex
import com.tutorial.hidayah.utils.parseHijrahFromAssets
import java.time.LocalDate
import java.util.Calendar


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarScreen(
    navController: NavController,
) {
    val context = LocalContext.current
//    val hijrahDate = HijrahDate.now()
//    println("hijraDate: $hijrahDate")
    val hijrahData = parseHijrahFromAssets(context)
    val hijriYear = 1446
    val hijriMonths = hijrahData[hijriYear]
    val pagerState = rememberPagerState { hijriMonths?.size ?: 0 }
    /*LaunchedEffect(true) {
        pagerState.animateScrollToPage(8)
    }*/
    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth()
    ) { month -> //start from 0 that can be make mistakes therefore adding +1 can prevent
        val daysInHijriMonth = hijriMonths?.get(month) ?: 29
        CalendarItem(
            hijrahData = hijrahData,
            /*navController = navController,*/
            year = hijriYear,
            /*firstDayOfHijriMonth = firstDayOfHijriMonth,*/
            hijriMonth = month + 1,
            daysInHijriMonth = daysInHijriMonth
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CalendarItem(
    hijrahData:  Map<Int, List<Int>>,
//    navController: NavController,
    year: Int = 2025,
    /*firstDayOfHijriMonth: Int,*/
    hijriMonth: Int,//month: Int = 2, // February (1-based index)
    daysInHijriMonth: Int,
) {
    val boxSize = 35
    val spaceBetweenBox = 15
    val week = listOf("Sun", "Mon", "Tue", "Wed", "Thur", "Fri", "Sat")

    //val monthLastDays = getMonthLastDays(year)

    val daysInMonth = remember { daysInHijriMonth } //monthLastDays[month - 1]

    //getFirstDayOfMonth(year, month) // 0 = Sunday, 1 = Monday, etc.
    val firstDayOfMonth = getHijriStartDayIndex(year, hijriMonth, hijrahData) ?: 1

    LaunchedEffect(true) {
        println("firstDayOfMonth: $firstDayOfMonth")
    }

    val totalCells = (firstDayOfMonth) + daysInMonth
    val rows = (totalCells + 6) / 7 // Ensure enough rows to fit all days

    val selectedBoxColor = Color(0xFF008EA0)
    val selectedBoxDay by remember { mutableStateOf((LocalDate.now().dayOfMonth)) }


    Box(
        modifier = Modifier
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF98F0FF),
                        Color(0xFFF2FBFF)
                    ),
                )
            )
            /*.padding(top = 58.dp)*/
            .fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TopAppBar(
                title = { Text("Calendar") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                ),
                navigationIcon = {
                    IconButton(
                        onClick = { /*navController.navigateUp()*/ }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.KeyboardArrowLeft,
                            contentDescription = "KeyboardArrowLeft"
                        )
                    }
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            WeekDayHeaders(
                spaceBetweenBox = spaceBetweenBox,
                week = week,
                boxSize = boxSize,
                modifier = Modifier
            )
            Spacer(modifier = Modifier.height(16.dp))
            CalendarGrid(
                modifier = Modifier,
                rows = rows,
                boxSize = boxSize.dp,
                firstDayOfMonth = firstDayOfMonth,
                daysInMonth = daysInMonth
            )
        }
    }
}

@Composable
fun WeekDayHeaders(
    spaceBetweenBox: Int,
    week: List<String>,
    boxSize: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(0.90f)
            .clip(RoundedCornerShape(4.dp))
            .height(40.dp)
            .background(Color.White.copy(0.6f)),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        week.forEach { day ->
            Box(
                modifier = Modifier
                    .size(boxSize.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = day,
                    color = Color.Gray,
                )
            }
        }
    }
}

@Composable
fun CalendarGrid(
    modifier: Modifier = Modifier,
    rows: Int, // Number of rows in the calendar grid
    boxSize: Dp, // Size of each date box
    firstDayOfMonth: Int, // Index of the first day of the month
    daysInMonth: Int, // Total number of days in the month
) {
    var countDay = 1
    for (i in 0 until rows) {
        Row(
            modifier = modifier
                .fillMaxWidth(0.90f)
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {
            for (j in 0 until 7) {
                val cellIndex = i * 7 + j
                Box(
                    modifier = Modifier
                        .size(boxSize)
                        .clip(CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    if (cellIndex >= firstDayOfMonth && countDay <= daysInMonth) {
                        Text(
                            text = "${countDay++}",
                        )
                    }
                }
            }
        }
    }
}

//@RequiresApi(Build.VERSION_CODES.O)
//@Preview(name = "Phone", device = "spec:width=411dp,height=891dp")
//@Preview(name = "Tablet", device = "spec:width=1280dp,height=800dp,dpi=240")
//@Preview(name = "Foldable", device = "spec:width=673dp,height=841dp")
//@Preview(name = "Desktop", widthDp = 1024, heightDp = 768)
//@Composable
//private fun CalenderScreenPreview() {
//    HidayahTheme {
//        CalendarItem(
//            1446,
//            4,
//            25
//        )
//    }
//}

fun getMonthLastDays(year: Int): List<Int> {
    val isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
    return listOf(31, if (isLeapYear) 29 else 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)
}

fun getFirstDayOfMonth(year: Int, month: Int): Int {
    val calendar = Calendar.getInstance().apply {
        set(year, month - 1, 1) // Java Calendar uses 0-based index for months
    }
    return calendar.get(Calendar.DAY_OF_WEEK) - 1 // Convert to 0-based index
}
