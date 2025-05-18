package com.tutorial.hidayah.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.tutorial.hidayah.R
import com.tutorial.hidayah.presentation.screens.tabscreen.FavouriteScreen
import com.tutorial.hidayah.presentation.screens.tabscreen.JuzScreen
import com.tutorial.hidayah.presentation.screens.tabscreen.surahscreen.SurahScreen
import com.tutorial.hidayah.presentation.viewmodels.SurahViewModel2

val tabItems = listOf(
    "Surah",
    "Juz",
    "Favourite"
)

@Composable
fun QuranReadingScreen(
    navController: NavHostController,
) {
    Scaffold(
        topBar = {
            QuranScreenTopBar(navController)
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
//                .padding(bottom = 83.dp)
                .padding(innerPadding), //for bottom padding
        ) {
            QuranReadingSheetContent(navController)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranScreenTopBar(navController: NavHostController) {
    val topBarColor = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(0.3f), // Start color
            MaterialTheme.colorScheme.background
        )
    )
    TopAppBar(
        expandedHeight = 52.dp,
        title = {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Quran",
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily(Font(R.font.poppins_medium)),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Image(
                    painterResource(R.drawable.quran_ul_kareem_png),
                    null,
                    modifier = Modifier
                        .padding(start = 2.dp)
                        .size(60.dp),
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onBackground)
                )
            }
        },
        modifier = Modifier.background(topBarColor),
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color.Transparent,
            titleContentColor = Color.White,
            actionIconContentColor = Color.White,
            navigationIconContentColor = Color.White
        ),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranReadingSheetContent(
    navController: NavHostController,
    surahViewModel: SurahViewModel2 = hiltViewModel(),
) {
    val tabColor =
        if (isSystemInDarkTheme()) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primaryContainer
    val selectedTabIndex = surahViewModel.selectedTabIndex.value
    val pagerState = rememberPagerState {
        tabItems.size
    }
    LaunchedEffect(selectedTabIndex) {
        pagerState.animateScrollToPage(selectedTabIndex)
    }
    LaunchedEffect(pagerState.currentPage, pagerState.isScrollInProgress) {
        if (!pagerState.isScrollInProgress)
            surahViewModel.setSelectedTabIndex(pagerState.currentPage)
    }

    Column(
        modifier = Modifier.fillMaxSize(),
    ) {
        PrimaryTabRow(
            modifier = Modifier.padding(horizontal = 24.dp),
            containerColor = MaterialTheme.colorScheme.background,
            indicator = {
                TabRowDefaults.PrimaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(
                        selectedTabIndex,
                        matchContentSize = true
                    ),
                    color = tabColor
                )
            },
            selectedTabIndex = selectedTabIndex,
            divider = {
//                HorizontalDivider(
//                    modifier = Modifier.padding(horizontal = 16.dp),
//                    thickness = 0.8.dp,
//                    color = Color.Gray.copy(0.1f)
//                )
            }
        ) {
            tabItems.forEachIndexed { index, item ->
                val tabIndicator = if (index == selectedTabIndex) tabColor else Color.Gray
                Tab(
                    modifier = Modifier.fillMaxWidth(),
                    selected = index == selectedTabIndex,
                    onClick = {
                        surahViewModel.setSelectedTabIndex(index)
                    },
                    text = {
                        Text(
                            text = item,
                            fontSize = 17.sp,
                            letterSpacing = 1.sp,
                            color = tabIndicator
                        )
                    },
                )
            }
        }

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
        ) {
            when (it) {
                0 -> SurahScreen(navController)
                1 -> JuzScreen()
                2 -> FavouriteScreen()
            }
        }
    }
}

