package com.tutorial.hidayah

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import com.tutorial.hidayah.presentation.navigation.Graph
import com.tutorial.hidayah.presentation.navigation.Screen
import com.tutorial.hidayah.presentation.screens.QuranReadingScreen
import com.tutorial.hidayah.presentation.screens.UmmahScreen
import com.tutorial.hidayah.presentation.screens.medetailscreens.MeScreen

@Composable
fun HomeScreen(
    navController: NavHostController,
) {
    val entry by navController.currentBackStackEntryAsState()
    val currentDestination = entry?.destination
    val currentRoute = currentDestination?.route
    Scaffold(
        bottomBar = { BottomBar(navController = navController,currentRoute = currentRoute) }
    ){it.calculateTopPadding()
        HomeNavGraph(navController = navController)
    }
}

@Composable
fun HomeNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        route = Graph.HOME,
        startDestination = Screen.BottomScreens.Home.bRoute
    ){
            composable(Screen.BottomScreens.Home.bRoute) { HomeScreenNew(navController) }
            composable(Screen.BottomScreens.Ummah.bRoute) { UmmahScreen() }
            composable(Screen.BottomScreens.Quran.bRoute) { QuranReadingScreen(navController) }
            composable(Screen.BottomScreens.Me.bRoute) { MeScreen(navController) }
    }
}
