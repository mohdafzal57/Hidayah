package com.tutorial.hidayah.presentation.screens.medetailscreens

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.tutorial.hidayah.R
import com.tutorial.hidayah.presentation.screens.QuranReadingSheetContent
import com.tutorial.hidayah.presentation.viewmodels.NoteViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(onProfileClick: () -> Unit = {}) {
    val scaffoldState = rememberBottomSheetScaffoldState(
        bottomSheetState = rememberStandardBottomSheetState(SheetValue.PartiallyExpanded)
    )
    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetContent = {
        },
        sheetSwipeEnabled = false,
        sheetPeekHeight = 600.dp,
        sheetDragHandle = {}
    ) {
        Surface(
            modifier = Modifier.fillMaxSize().background(
                Brush.radialGradient(
                    listOf(
                        Color(0xFF4095BE),
//                        Color(0xFF1F7477),
                        Color(0xFF554C8A)

                    ),
                    center = Offset(-200 / 2.0f, 1200 / 2.0f),
                    radius = 1500/1.0f
                )
            ),
            color = Color.Transparent
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
            ) {
                //Mimic top app bar
                Spacer(Modifier.height(80.dp))
                ProfileDetail(
                    onProfileClick = {}
                )

            }
        }
    }

}

@Composable
fun ProfileDetail(onProfileClick: () -> Unit) {
    val intractionSource = remember { MutableInteractionSource() }


    //Start: Parent Row for Profile detail
    Row(
        modifier = Modifier
            .height(70.dp) // Adjust the height as needed for profile image
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(painter = painterResource(R.drawable.man), contentDescription = "profilePic",
            modifier = Modifier // removed size to control its parent row as needed
                .wrapContentSize()
                .clip(CircleShape)
                .clickable(
                    interactionSource = intractionSource,
                    indication = null
                ) {
                    onProfileClick()
                    Log.d("Tag", "profile clicked")
                })
        Spacer(Modifier.width(8.dp))
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("fsk99541")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(24.dp)
            ) {
                Icon(Icons.Default.PlayArrow, null)
                Spacer(Modifier.width(8.dp))
//                        Button(onClick = {}) { Text("Lv1") } // not working as desired
                Box(Modifier.background(Color.Blue)) {
                    Row {
                        Text("Lv1")
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null)
                    }
                }
                Spacer(Modifier.width(8.dp))
                Box(Modifier.background(Color.Gray)) {
                    Row {
                        Text("Badge")
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null)
                    }
                }
            }
        }
    }
    // End: profile detail

    Spacer(Modifier.height(16.dp))
    Row(
        modifier = Modifier
            .height(70.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("0")
            Text("Following")
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("0")
            Text("Following")
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("0")
            Text("Following")
        }
    }
}
