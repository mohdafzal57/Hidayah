package com.tutorial.hidayah.presentation.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.tutorial.hidayah.HomeScreenNew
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
fun NavGraph(
    navController: NavController,
) {
    NavHost(
        navController = navController as NavHostController,
        startDestination = Screen.BottomScreens.Home.bRoute,
        /*enterTransition = {
            slideInHorizontally(
                animationSpec = tween(
                    durationMillis = 500, // Slightly faster duration for a snappy feel
                    easing = FastOutSlowInEasing // Smooth easing curve
                ),
                initialOffsetX = { fullWidth -> fullWidth }, // Start from full width of the screen
            )
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> -fullWidth / 4 }, // Exit halfway off-screen
                animationSpec = tween(
                    durationMillis = 400, // Match enterTransition for consistency
                    easing = FastOutSlowInEasing
                )
            )
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { fullWidth -> -fullWidth / 4 }, // Enter halfway from the left
                animationSpec = tween(
                    durationMillis = 400,
                    easing = FastOutSlowInEasing
                )
            )
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { fullWidth -> fullWidth }, // Exit fully to the right
                animationSpec = tween(
                    durationMillis = 400,
                    easing = FastOutSlowInEasing
                )
            )
        }*/
        /*enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None }*/
        enterTransition = {
            slideInHorizontally(initialOffsetX = { it }) + fadeIn()
        },
        exitTransition = {
            slideOutHorizontally(targetOffsetX = { -it }) + fadeOut()
        },
        popEnterTransition = {
            slideInHorizontally(initialOffsetX = { -it }) + fadeIn()
        },
        popExitTransition = {
            slideOutHorizontally(targetOffsetX = { it }) + fadeOut()
        }
    ) {
        // Bottom navigation screens
//        composable(Graph.HOME){
//            HomeScreen(navController)
//        }
        composable(Screen.BottomScreens.Ummah.bRoute) { UmmahScreen() }
        composable(
            Screen.BottomScreens.Quran.bRoute,

            // abhi ka kaam hai clean architecture ko follow kar raha hai.

            enterTransition = {
                fadeIn(animationSpec = tween(500)) + scaleIn(initialScale = 0.95f)
            },
            exitTransition = {
                fadeOut(animationSpec = tween(300)) + scaleOut(targetScale = 1.05f)
            }
            // end



            /*popEnterTransition = {
                slideIntoContainer(
                    animationSpec = tween(500),
                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
                    initialOffset = { it/4 }
                )
            },
            enterTransition = {
                slideIntoContainer(
                    animationSpec = tween(500),
                    towards = AnimatedContentTransitionScope.SlideDirection.Left,
                    initialOffset = { it/4 }
                )
            }*/
            /*
                        popExitTransition = {
                            slideOutOfContainer(
                                animationSpec = tween(500),
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                targetOffset = { it/4 }
                            )
                        }
            */
        ) { QuranReadingScreen(navController) }
        composable(Screen.BottomScreens.Me.bRoute) { MeScreen(navController) }

        // Home screen nested destinations with transitions
        composable(Screen.HomeScreens.Home.hRoute) { HomeScreenNew(navController) }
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
        composable(Screen.TabScreen.Surah.tRoute,
            enterTransition = {
                fadeIn(animationSpec = tween(500)) + scaleIn(initialScale = 0.95f)
            },
            exitTransition = {
                fadeOut(animationSpec = tween(300)) + scaleOut(targetScale = 1.05f)
            }
            ) { SurahScreen(navController) }

        composable(
            Screen.TabScreen.SurahDetail.tRoute + "/{surahId}/{surahType}/{ayahIndex}",
            enterTransition = {
                slideInHorizontally(tween(500, easing = LinearOutSlowInEasing)){it}
            },
            exitTransition = {
                fadeOut(animationSpec = tween(600)) + scaleOut(targetScale = 1.2f)
            },
            popEnterTransition = {
                slideInHorizontally(tween(500, easing = LinearOutSlowInEasing)){it}
            },
            popExitTransition = {
                fadeOut(animationSpec = tween(300)) + scaleOut(targetScale = 1.2f)
            },
            arguments = listOf(
                navArgument("surahId") {
                    type = NavType.IntType
                    defaultValue = 0;
                    nullable = false
                },
                navArgument("ayahIndex") {
                    type = NavType.IntType
                    defaultValue = 0;
                    nullable = false
                },
                navArgument("surahType") {
                    type = NavType.StringType
                    defaultValue = "Surah";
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

object Graph {
    const val ROOT = "root_graph"
    const val AUTHENTICATION = "auth_graph"
    const val HOME = "home_graph"
    const val DETAILS = "details_graph"
}
