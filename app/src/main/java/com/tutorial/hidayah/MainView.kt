package com.tutorial.hidayah

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.interaction.Interaction
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import com.tutorial.hidayah.presentation.navigation.NavGraph
import com.tutorial.hidayah.presentation.navigation.screenInbottom
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainView(
    navController: NavController,
) {
    val entry by navController.currentBackStackEntryAsState()
    val currentDestination = entry?.destination
    val currentRoute = currentDestination?.route
    val bottomBarRoutes = screenInbottom
    val isBottomBarVisible = currentRoute in screenInbottom.map { it.bRoute }


    Scaffold(
        containerColor = Color.Transparent,
//        topBar = { TopBar(navController, currentRoute) },
//        topBar = {
//            when{
//                currentRoute in listOf("99_names2","99_names", "jantari","dua") ->
//                    TopAppBar(
//                        title = {
//                            Text(currentRoute.toString())
//                        },
//                        navigationIcon = {
//                            IconButton(onClick = { navController.popBackStack() }) {
//                                Icon(
//                                    Icons.AutoMirrored.Default.KeyboardArrowLeft,
//                                    contentDescription = null, tint = Color.Black,
//                                )
//                            }
//                        }
//                    )
//            }
//        },
        bottomBar = {
            when{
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
    ) { it.calculateTopPadding()
        NavGraph(navController)
    }
//    NavGraph(navController)

}
@Composable
fun BottomBar(navController: NavController, currentRoute: String?) {
//    if (currentRoute == "home" || currentRoute == "me" || currentRoute == "ummah" || currentRoute == "quran")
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
                    interactionSource = NoRippleInteractionSource(),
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
// NO RIPPLE EFFECT!!..IMPORTANT..!!!
class NoRippleInteractionSource : MutableInteractionSource {

    override val interactions: Flow<Interaction> = emptyFlow()

    override suspend fun emit(interaction: Interaction) {}

    override fun tryEmit(interaction: Interaction) = true

}
