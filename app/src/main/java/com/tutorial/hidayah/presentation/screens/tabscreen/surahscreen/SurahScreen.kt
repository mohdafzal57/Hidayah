package com.tutorial.hidayah.presentation.screens.tabscreen.surahscreen

/*
@Composable
fun SurahScreen(viewModel: SurahViewModel,navController: NavHostController) {
    val surahListState by viewModel.surahListState.observeAsState(SurahListState())

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when {
            surahListState.isLoading -> {
                // Show loading indicator
                CircularProgressIndicator()
            }

            surahListState.error != null -> {
                // Show error message
                Text("Error: ${surahListState.error}")
            }

            surahListState.surahList != null -> {
                // Display the list of surahs
                LazyColumn() {
                    items(surahListState.surahList!!.data) { surah ->
                        SurahListItem(surah){
                            viewModel.fetchSurah(surah.number)
                            navController.navigate(Screen.TabScreen.Surah.tRoute )
                        }
                    }
                }
            }
        }
    }
}
*/


import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.tutorial.hidayah.R
import com.tutorial.hidayah.domain.model.SurahItem
import com.tutorial.hidayah.presentation.navigation.Screen
import com.tutorial.hidayah.ui.theme.ArabicCalligraphyFont
import com.tutorial.hidayah.utils.quranLoad

@Composable
fun SurahScreen(
    navController: NavController,
) {
    val context = LocalContext.current
    val surahList = remember {
        quranLoad(context)
    }

    val cornerRadius = remember { Animatable(20f) } // Start with rounded corners

    LaunchedEffect(Unit) {
        cornerRadius.animateTo(0f, animationSpec = tween(500)) // Animate to flat
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                shape = RoundedCornerShape(cornerRadius.value.dp)
                clip = true
            }
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        LazyColumn {
            items(surahList) { surah ->
                SurahListItem(surah) { surahId, surahType, ayahIndex ->
                    /*viewModel.fetchSurah(surah.number)*/
                    navController.navigate(Screen.TabScreen.SurahDetail.tRoute + "/$surahId/$surahType/$ayahIndex")
                }
            }
        }

    }
}


@Composable
fun SurahListItem(surah: SurahItem, onItemClick: (Int, String, Int) -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .clickable {
                onItemClick(
                    surah.surahId.toInt(),
                    surah.type,
                    surah.ayahIndex.toInt()
                )
            }) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp, horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (surah.type == "Surah") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.padding(end = 16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.start_icon),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                            colorFilter = if (isSystemInDarkTheme()) ColorFilter.tint(
                                Color(
                                    0xFF323232
                                )
                            ) else null
                        )
                        Text(text = surah.surahId, fontSize = 10.sp)
                    }
                    Column {
                        Row {
                            Text(text = surah.nameTranslate, fontSize = 16.sp)
                            Text(
                                surah.name,
                                style = TextStyle(
                                    fontFamily = ArabicCalligraphyFont,
                                    fontSize = 24.sp,
                                ),
                                modifier = Modifier.padding(start = 16.dp),
                                fontWeight = FontWeight.W500,
                                fontSize = 18.sp
                            )
                        }
                        Text(
                            text = "${surah.type} - ${surah.ayahCount} ayahs",
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                    }
                }
                Text(surah.page, modifier = Modifier, fontSize = 12.sp, color = Color.Gray)
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(surah.type + "  " + surah.id, color = Color.Gray, fontSize = 14.sp)
                    Text(surah.page, modifier = Modifier, fontSize = 12.sp, color = Color.Gray)
                }
            }
        }

    }
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        thickness =  0.8.dp ,
        color = Color.Gray.copy(alpha = 0.1f)
    )
    if (false){
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            thickness =  5.dp ,
            color = Color.Gray.copy(alpha = 0.1f)
        )
    }
}


/*

@Composable
fun SurahListItem(surah: SurahList, onItemClick: (Int) -> Unit) {
    Column(Modifier.fillMaxWidth().clickable { onItemClick(surah.number) }) {
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            thickness = 0.8.dp,
            color = Color.Gray.copy(alpha = 0.12f)
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.padding(16.dp),
                    contentAlignment = Alignment.Center
                ){
                    Image(painter = painterResource(id = R.drawable.start_icon),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        colorFilter = if (isSystemInDarkTheme()) ColorFilter.tint(Color(0xFF323232)) else null
                    )
                    Text(text = surah.number.toString(), fontSize = 10.sp)
                }
                Column{
                    Text(text = surah.englishName, fontSize = 16.sp)
                    Text(text = "${surah.revelationType} - ${surah.numberOfAyahs} ayahs",color = Color.Gray, fontSize = 14.sp)
                }
            }
            Text(surah.name,modifier = Modifier.padding(end = 20.dp), fontWeight = FontWeight.W500, fontSize = 18.sp)
        }
    }
}
*/
