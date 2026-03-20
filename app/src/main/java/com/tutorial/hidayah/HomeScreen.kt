package com.tutorial.hidayah

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.tutorial.hidayah.presentation.navigation.Screen
import com.tutorial.hidayah.presentation.prayer_time_list.PrayerTimingsViewModel
import com.tutorial.hidayah.presentation.screens.hadees.DuaSection
import com.tutorial.hidayah.presentation.screens.home.HomeSheetContent
import com.tutorial.hidayah.presentation.prayer_time_list.PrayerTimingScreen
import java.time.format.DateTimeFormatter

@Composable
fun HomeScreen(navController: NavHostController) {
    val entry by navController.currentBackStackEntryAsState()
    val currentDestination = entry?.destination
    val currentRoute = currentDestination?.route

    HomeBottomSheet(navController)
}


@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeBottomSheet(navController: NavHostController) {
    val scaffoldState = rememberBottomSheetScaffoldState(
        bottomSheetState = rememberStandardBottomSheetState(SheetValue.PartiallyExpanded)
    )
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    // Set the peek height to be a fraction of the screen height
    val peekHeight =
        if (screenHeight > 825.dp) screenHeight - 510.dp else screenHeight * 0.5f - screenHeight * 0.06f//0.3f // 30% of screen height, adjust as needed screenHeight * 0.5f - 20.dp
    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetContainerColor = Color.Transparent,
        sheetShadowElevation = 0.dp,
        sheetDragHandle = {
            Box(
                modifier = Modifier.size(22.dp, 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp, 3.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(Color.Gray.copy(0.3f))
                )
            }
        },
        sheetPeekHeight = if (screenHeight < 600.dp) 110.dp else peekHeight, //380.dp
        sheetContent = {
            Box(
                Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(topStart = 15.dp, topEnd = 15.dp))
                    .background(MaterialTheme.colorScheme.background)
            ) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ) {
                    HomeSheetContent(navController)
                    DuaSection()
                }
            }
        }
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            BackgroundImage()
            HidayahLogoAndSettings()
            MainContentColumn(navController = navController)
        }
    }
}


@Composable
private fun createBackgroundGradient() = Brush.verticalGradient(
    colors = listOf(
        MaterialTheme.colorScheme.surface,
        Color.Black.copy(0.05f)
    )
)

@Composable
private fun BackgroundImage() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight() // Ensure the height wraps the content
    ) {
        Image(
            painter = painterResource(id = R.drawable.sky_masjid_image2),
            contentDescription = "sky_masjid_image",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter) // Alignment within this Box works properly
        )
    }
}

@Composable
private fun HidayahLogoAndSettings() {
    Box(
        modifier = Modifier
            .fillMaxWidth() // Ensures the Box takes full width
            .padding(top = 40.dp, start = 16.dp, end = 16.dp),
        contentAlignment = Alignment.Center // Centers content within Box
    ) {
        HidayahLogoAndSetting()
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun MainContentColumn(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 50.dp), // Adjust padding as needed to position it correctly
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DateBoxSection()
        Spacer(Modifier.height(20.dp))
        JantariSection(navController = navController)
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun DateBoxSection(
    viewModel: PrayerTimingsViewModel = hiltViewModel()
) {
    Box(
        modifier = Modifier
            .padding(start = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        val salahTime = viewModel.getNextPrayerTime()
            .toLocalTime()
            .format(DateTimeFormatter.ofPattern("h:mm a"))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = viewModel.nextPrayerTimeAndName.first,
                modifier = Modifier,
                fontSize = 22.sp,
                color = Color(0xFFF9FFF9),
                lineHeight = 1.sp,
                style = MaterialTheme.typography.headlineLarge.copy(
                    shadow = Shadow(
                        color = Color(0xFF2B677F),
                        offset = Offset(0f, 2f),
                        blurRadius = 5f
                    )
                )
            )

            Row(modifier = Modifier.padding(start = 16.dp)) {
                Text(
                    text = salahTime?.toString()?.substringBefore(" ") ?: "00:00",
                    fontSize = 48.sp,
                    lineHeight = 1.sp,
                    fontWeight = FontWeight.W900,
                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                    color = Color.White,
                    style = TextStyle(
                        shadow = Shadow(
                            color = Color(0xFF278195),
                            offset = Offset(0f, 8f),
                            blurRadius = 5f
                        )
                    )
                )

                Text(
                    text = salahTime.toString().substringAfter(" ").uppercase(),
                    fontSize = 20.sp,
                    color = Color(0xFFF9FFF9),
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                    modifier = Modifier
                        .align(Alignment.Bottom)
                        .padding(start = 10.dp),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        shadow = Shadow(
                            color = Color(0xFF2B677F),
                            offset = Offset(0f, 8f),
                            blurRadius = 5f
                        )
                    )
                )
            }
            Text(
                text = "Next Prayer in ${viewModel.restTime.collectAsState().value}",
                fontSize = MaterialTheme.typography.labelLarge.fontSize,
                style = TextStyle(
                    shadow = Shadow(
                        Color.Black.copy(0.3f),
                        Offset(0f, 4f),
                        blurRadius = 5f
                    )
                ),
                color = Color.White
            )
        }

    }
}

@Composable
private fun JantariSection(navController: NavController) {
    Box {
        JantariCoverBox()
        JantariTimingBoxContainer(navController = navController)
    }
}

@Composable
private fun JantariCoverBox() {
    val backgroundGradient = createBackgroundGradient()
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(10.dp))
            .alpha(0.8f)
            .background(backgroundGradient)
            .height(380.dp)
    )
}


@Composable
private fun JantariTimingBoxContainer(
    navController: NavController,
) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .alpha(0.8f)
            .height(380.dp)
    ) {
        PrayerTimingScreen(
            navigateToCalenderScreen = {
                navController.navigate(Screen.HomeScreens.CalendarScreen.hRoute)
            }
        )
    }
}


@Composable
fun HidayahLogoAndSetting() {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .wrapContentSize()
                .clip(RoundedCornerShape(20.dp))
                .background(Color(0xD812606C))
                .width(90.dp)
                .padding(vertical = 2.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "HIDAYA",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.align(Alignment.Center),
                color = Color.White
            )
        }
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(CircleShape)
                .background(Color(0xDF12606C))
                .padding(vertical = 2.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Settings, null, tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}