package com.tutorial.hidayah.presentation.screens.tabscreen.surahscreen

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tutorial.hidayah.R
import com.tutorial.hidayah.domain.model.AyahItem


@Composable
fun SurahScreenDetail(
    surahId: Int,
    ayahIndex: Int,
    surahType: String,
    viewModel: SurahViewModel = hiltViewModel(),
) {
    var selectedFontSize by remember { mutableIntStateOf(26) }
    val ayahList by viewModel.ayahs.collectAsState()
    var expanded by remember { mutableStateOf(false) }
    val listState = rememberLazyListState()

    val transition = remember { Animatable(0f) } // Start as flat

    LaunchedEffect(Unit) {
        transition.animateTo(20f, animationSpec = tween(500)) // Rounded when leaving
    }


    LaunchedEffect(viewModel.loadAyahs(surahId)) {
        if (surahType != "Surah") {
            listState.scrollToItem(ayahIndex)
        }
    }

    Scaffold (
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                shape = RoundedCornerShape(transition.value.dp)
                clip = true
            },
    ) { pd ->
        Row(
            modifier = Modifier.padding(pd).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(viewModel.ayahInfo() /*"Juz " + ayahList[0].juzId + ", " + "Hizb " + ayahList[0].hizbId*/
            , modifier = Modifier.padding(start = 8.dp))
            Box(
                modifier = Modifier,
            ) {
                IconButton(onClick = { expanded = true }) {
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Font Size")
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    val fontSizes = listOf(14, 18, 22, 28, 32)
                    fontSizes.forEach { fontSize ->
                        DropdownMenuItem(
                            text = { Text("Font Size $fontSize") },
                            onClick = {
                                selectedFontSize = fontSize
                                expanded = false
                            }
                        )
                    }
                }
            }
        }
        LazyColumn(
            modifier = Modifier
                .padding(pd)
                .fillMaxSize()
                .padding(top = 48.dp),
            state = listState
        ) {
            item {
                Image(
                    painterResource(R.drawable.bismillah_png),
                    contentDescription = "bismillah",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp)
                        .padding(16.dp),
                    colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSurface)
                )
            }
            items(ayahList) { ayah ->
                AyahListItem(ayah, fontSize = selectedFontSize)
            }
        }
    }
}


@Composable
fun AyahListItem(ayah: AyahItem, fontSize: Int) {
    Column(
        modifier = Modifier/*.fillMaxWidth()*/,
        verticalArrangement = Arrangement.Center
    ) {
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 16.dp),
            thickness = 0.6.dp,
            color = Color.Gray.copy(alpha = 0.3f)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 32.dp),
            horizontalArrangement = Arrangement.End
        ) {
            Box(
                modifier = Modifier
                    .padding(top = 10.dp, start = 10.dp)
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(Color.Gray.copy(0.2f))

            ) {
                Text(
                    text = ayah.ayahIndex,
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            Text(
                text = ayah.text, fontSize = fontSize.sp, lineHeight = 40.sp,
                fontFamily = FontFamily(Font(R.font.uthmanic_hafs)),
                modifier = Modifier
                    .drawWithContent { drawContent() }, textAlign = TextAlign.End
            )
        }
//        Text(text = ayah.page, modifier = Modifier.align(Alignment.CenterHorizontally))
    }
}


/*
@Composable
fun SurahCard(surahState: SurahState) {
    val surahEnglishName = surahState.surahResponse!!.data.englishName
    val surahName = surahState.surahResponse.data.name
    val translatedName = surahState.surahResponse.data.englishNameTranslation
    val POPPINS = FontFamily(Font(R.font.poppins_medium))

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 300.dp, max = 300.dp)
            .padding(32.dp)
            .shadow(
                elevation = 20.dp, // Shadow radius
                shape = MaterialTheme.shapes.medium,
                clip = false,
                ambientColor = Color(0xFF008192), // Dark blue shadow color
                spotColor = Color(0xFF007B89) // Adjust as per your color requirement
            )// Set the rotation to achieve the desired angle
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF58F6E9),
                        Color(0xFF34C0D3),
                        Color(0xFF2C94BA)
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(900f, 700f)
                )
            )
            .clip(MaterialTheme.shapes.medium)
    ) {
        Image(
            painter = painterResource(id = R.drawable.b1),
            contentDescription = "blended_quran_image",
            modifier = Modifier
                .alpha(0.2f)
                .size(300.dp)
                .align(Alignment.BottomEnd)
                .offset(40.dp, 80.dp)
        )
        Column(
            Modifier
                .fillMaxSize()
                .padding(bottom = 60.dp, top = 16.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                surahEnglishName,
                fontSize = 28.sp,
                textAlign = TextAlign.Center,
                fontFamily = POPPINS,
                fontWeight = FontWeight.Normal,
                color = Color.White // Set text color to white
            )
            Text(
                translatedName,
                fontSize = 18.sp,
                textAlign = TextAlign.Center,
                fontFamily = POPPINS,
                color = Color.White // Set text color to white
            )
            Text(
                surahName,
                fontSize = 20.sp,
                textAlign = TextAlign.Center,
                color = Color.White // Set text color to white
            )
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 32.dp),
                thickness = 0.6.dp,
                color = Color.White.copy(0.5f)
            )
            Row {
                Text(
                    surahState.surahResponse.data.revelationType.uppercase(),
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center,
                    fontFamily = POPPINS,
                    color = Color.White // Set text color to white
                )
                Text(
                    " - ",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    color = Color.White // Set text color to white
                )
                Text(
                    surahState.surahResponse.data.numberOfAyahs.toString() + " VERSES",
                    fontSize = 18.sp,
                    textAlign = TextAlign.Center,
                    fontFamily = POPPINS,
                    color = Color.White // Set text color to white
                )
            }
        }

    }
}
*/

//@Preview(showBackground = true)
//@Composable
//fun SurahCardPre() {
//    SurahCard()
//}
