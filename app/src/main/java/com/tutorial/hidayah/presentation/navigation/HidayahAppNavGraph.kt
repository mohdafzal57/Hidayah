package com.tutorial.hidayah.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.tutorial.hidayah.HomeScreen
import com.tutorial.hidayah.presentation.screens.CalendarScreen
import com.tutorial.hidayah.presentation.screens.DuasScreen
import com.tutorial.hidayah.presentation.screens.JantariScreen
import com.tutorial.hidayah.presentation.screens.NoteCreate
import com.tutorial.hidayah.presentation.screens.NoteScreen
import com.tutorial.hidayah.presentation.screens.QuranReadingScreen
import com.tutorial.hidayah.presentation.screens.UmmahScreen
import com.tutorial.hidayah.presentation.screens.asmaulhusna.AsmaUlHusnaImagesScreen
import com.tutorial.hidayah.presentation.screens.asmaulhusna.AsmaUlHusnaListScreen
import com.tutorial.hidayah.presentation.screens.medetailscreens.MeScreen
import com.tutorial.hidayah.presentation.screens.tabscreen.surahscreen.SurahScreen
import com.tutorial.hidayah.presentation.screens.tabscreen.surahscreen.SurahScreenDetail


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HidayahAppNavGraph(
    navController: NavController,
) {
    NavHost(
        navController = navController as NavHostController,
        startDestination = Screen.BottomScreens.Home.bRoute,
    ) {
        composable(Screen.BottomScreens.Ummah.bRoute) { UmmahScreen() }
        composable(
            Screen.BottomScreens.Quran.bRoute
        ) { QuranReadingScreen(navController) }
        composable(Screen.BottomScreens.Me.bRoute) { MeScreen(navController) }

        // Home screen nested destinations with transitions
        composable(Screen.HomeScreens.Home.hRoute) { HomeScreen(navController) }
        composable(Screen.HomeScreens.Jantari.hRoute) { JantariScreen() }
        composable(Screen.HomeScreens.AsmaUlHusnaList.hRoute) { AsmaUlHusnaListScreen() }
        composable(Screen.HomeScreens.AsmaUlHusnaImages.hRoute) { AsmaUlHusnaImagesScreen() }
        composable(Screen.HomeScreens.DuasScreen.hRoute) { DuasScreen() }
        composable(Screen.HomeScreens.NoteScreen.hRoute) { NoteScreen(navController) }

        composable(
            route = "${Screen.HomeScreens.NoteDetail.hRoute}/{noteId}",
            arguments = listOf(navArgument("noteId") {
                type = NavType.LongType; defaultValue = 0L; nullable = false
            })
        ) {
            val noteId = it.arguments?.getLong("noteId") ?: 0L
            NoteCreate(navController, noteId)
        }

        composable(Screen.HomeScreens.CalendarScreen.hRoute ){
            CalendarScreen(navController)
        }
        composable(Screen.TabScreen.Surah.tRoute) { SurahScreen(navController) }

        composable(
            Screen.TabScreen.SurahDetail.tRoute + "/{surahId}/{surahType}/{ayahIndex}",
            arguments = listOf(
                navArgument("surahId") {
                    type = NavType.IntType
                    defaultValue = 0
                    nullable = false
                },
                navArgument("ayahIndex") {
                    type = NavType.IntType
                    defaultValue = 0
                    nullable = false
                },
                navArgument("surahType") {
                    type = NavType.StringType
                    defaultValue = "Surah"
                    nullable = false
                }
            )
        ) {
            val surahId = it.arguments?.getInt("surahId") ?: 0
            val ayahIndex =
                it.arguments?.getInt("ayahIndex") ?: 0 // Default to ayahIndex 1 if not provided
            val surahType = it.arguments?.getString("surahType") ?: "Surah"
            SurahScreenDetail(surahId, ayahIndex, surahType)
        }
    }
}
