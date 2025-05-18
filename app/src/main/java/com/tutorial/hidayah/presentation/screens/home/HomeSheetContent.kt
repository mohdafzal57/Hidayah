package com.tutorial.hidayah.presentation.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.tutorial.hidayah.presentation.navigation.screenInHome
import com.tutorial.hidayah.presentation.navigation.screenMap

@Composable
fun HomeSheetContent(navController: NavController) {
    fun <K, V> HashMap<K, V>.getKey(value: V): K? {
        return this.entries.firstOrNull { it.value == value }?.key
    }
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly, // Distributes items evenly
        modifier = Modifier.fillMaxWidth()
    ) {
        screenInHome.forEach { screen ->
            val screenTitle = screenMap[screen] ?: "undefined"
            HomeListItem(screenTitle, screen.icon) { route ->
                val value = screenMap.getKey(route)?.hRoute
                navController.navigate(value.toString()) {
                    popUpTo(navController.graph.startDestinationId) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        }
    }
}

@Composable
fun HomeListItem(
    text: String, icon: Int,
    onItemClick: (String) -> Unit = {},
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(horizontal = 2.dp)
            .clickable(
                interactionSource = null,
                indication = null
            ) { onItemClick(text) }
    ) {
        Box(
            modifier = Modifier
                .clip(CircleShape)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(
                            Color(
                                0x1700E5FF
                            ), Color(0x0802E2FF)
                        )
                    )
                ), //4, Color(0x1402E2FF)
            contentAlignment = Alignment.Center
        ) {
            Image(
                painterResource(icon), null,  //34
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .wrapContentSize()
                    .size(50.dp)
                    .padding(2.dp),
                alignment = Alignment.Center
            )
        }
        Text(text, fontSize = 12.sp, color = Color.Gray)
    }
}

