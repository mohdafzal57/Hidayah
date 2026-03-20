package com.tutorial.hidayah

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.tutorial.hidayah.presentation.navigation.HidayahAppNavGraph
import com.tutorial.hidayah.presentation.navigation.screenInbottom

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HidayahAppScaffold(
    navController: NavController,
) {
    val entry by navController.currentBackStackEntryAsState()
    val currentDestination = entry?.destination
    val currentRoute = currentDestination?.route
    val isBottomBarVisible = currentRoute in screenInbottom.map { it.bRoute }


    Scaffold(
        bottomBar = {
            when {
                currentRoute in screenInbottom.map { it.bRoute } -> {
                    BottomBar(navController, currentRoute)
                }
            }
            AnimatedVisibility(
                visible = isBottomBarVisible,
                enter = fadeIn(animationSpec = tween(durationMillis = 160, easing = LinearEasing)),
                exit = fadeOut(animationSpec = tween(durationMillis = 160, easing = LinearEasing))
            ) {
                BottomBar(navController, currentRoute)
            }
        },
    ) {
        it.calculateTopPadding()
        HidayahAppNavGraph(navController)
    }
}

@Composable
fun BottomBar(navController: NavController, currentRoute: String?) {
    BottomAppBar(
        containerColor = MaterialTheme.colorScheme.background,
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
        ) {
            screenInbottom.forEach { screen ->
                val isSelected = currentRoute == screen.bRoute
                val iconColor by animateColorAsState(
                    if (isSelected) Color(0xFF19A5AC) else Color(0xFF359999)
                )
                val alpha by animateFloatAsState(if (isSelected) 1f else 0.6f, label = "")
                NavigationBarItem(
                    enabled = true,
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent,
                        selectedIconColor = Color.Transparent,
                        selectedTextColor = Color.Transparent,
                        unselectedIconColor = Color.Transparent,
                        unselectedTextColor = Color.Transparent,
                        disabledIconColor = Color.Transparent,
                        disabledTextColor = Color.Transparent,
                    ),
                    selected = isSelected,
                    onClick = {
                        navController.navigate(screen.bRoute) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = {
                        Icon(
                            painter = painterResource(id = screen.icon),
                            contentDescription = screen.title,
                            modifier = Modifier
                                .alpha(alpha),
                            tint = iconColor
                        )
                    },
                    label = {
                        Text(
                            screen.title,
                            modifier = Modifier
                                .alpha(alpha),
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            color = iconColor
                        )
                    },
                )
            }
        }
    }
}