package com.example.campus360.ui.screens

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.navigation.compose.composable
import androidx.compose.material3.*
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument

@Composable
fun BottomNavBar(navController: NavController, currentRoute: String?) {
    val navBarIconColors = NavigationBarItemDefaults.colors(
        indicatorColor = MaterialTheme.colorScheme.background,
        unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(0.75f),
        unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(0.75f),
        selectedIconColor = MaterialTheme.colorScheme.onSurface,
        selectedTextColor = MaterialTheme.colorScheme.onSurface
    )

    NavigationBar (
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        NavigationBarItem(
            selected = (currentRoute == Screens.OVERVIEW),
            onClick = { navController.navigate(Screens.OVERVIEW) },
            icon = { Icon(Icons.Default.Map, contentDescription = null) },
            label = { Text("Overview") },
            colors = navBarIconColors
        )
        NavigationBarItem(
            selected = (currentRoute == Screens.SEARCH),
            onClick = { navController.navigate(Screens.SEARCH) },
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Home") },
            colors = navBarIconColors
        )
        NavigationBarItem(
            selected = (currentRoute == Screens.HISTORY),
            onClick = { navController.navigate(Screens.HISTORY) },
            icon = { Icon(Icons.Default.History, contentDescription = null) },
            label = { Text("History") },
            colors = navBarIconColors
        )
    }
}

@Preview
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val focusManager = LocalFocusManager.current

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = {
            TopBar(navController, currentRoute)
        },
        bottomBar = {
            BottomNavBar(navController, currentRoute)
        },
        modifier = Modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null
        ) {
            focusManager.clearFocus() // Unfocus inputs when press elsewhere
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screens.SEARCH,
            modifier = Modifier.padding(innerPadding)
        ) {
            // Main screens
            composable(Screens.OVERVIEW) { OverviewScreen { startNavigation(navController, it.name) } }
            composable(Screens.SEARCH) { SearchScreen { startNavigation(navController, it.name) } }
            composable(Screens.HISTORY) { HistoryScreen() }

            // Navigation
            composable("${Screens.STARTNAV}/{location}",listOf(
                navArgument("location") { type = NavType.StringType }
            )) {
                val locationString = it.arguments?.getString("location")
                if (locationString != null) {
                    SetRoomScreen(locationString) { room ->
                        val encodedDestination = Uri.encode(locationString)
                        val encodedCurrent = Uri.encode(room.name)
                        navController.navigate("${Screens.NAVIGATION}/$encodedDestination/$encodedCurrent")
                    }
                }
            }
            composable("${Screens.NAVIGATION}/{destination}/{current}", listOf(
                navArgument("destination") { type = NavType.StringType },
                navArgument("current") { type = NavType.StringType }
            )) {
                val destination = it.arguments?.getString("destination")
                val current = it.arguments?.getString("current")
                if (destination != null && current != null)
                    NavigationScreen(destination, current)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(navController: NavController, currentRoute: String?) { // Topbar from documentation with modifications
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
        ),
        title = {
            AnimatedVisibility(
                visible = (currentRoute != Screens.SEARCH),
                enter = slideInVertically(initialOffsetY = { -it * 2 }),
                exit = fadeOut(
                    animationSpec = tween(
                        durationMillis = 500,
                        easing = EaseInOut
                    )
                )
            ) {
                Text("Campus360", modifier = Modifier.testTag("topTitle"))
            }
        },
        navigationIcon = {
            IconButton(
                modifier = Modifier.testTag("topBack"),
                onClick = {
                    navController.navigateUp()
                }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Default.ArrowBack,
                    contentDescription = "Go back",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    )
}

object Screens {
    const val SEARCH = "search"
    const val OVERVIEW = "overview"
    const val HISTORY = "history"
    const val STARTNAV = "setroomscreen"
    const val NAVIGATION = "navigation"
}

fun startNavigation(navController: NavHostController, locationString: String) {
    val encoded = Uri.encode(locationString)
    navController.navigate("${Screens.STARTNAV}/$encoded")
}
