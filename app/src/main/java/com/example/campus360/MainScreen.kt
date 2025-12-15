package com.example.campus360

import androidx.compose.runtime.Composable
import androidx.navigation.compose.composable
import androidx.compose.material3.*
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar (
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        NavigationBarItem(
            selected = (currentRoute == Screens.OVERVIEW),
            onClick = { navController.navigate(Screens.OVERVIEW) },
            icon = { Icon(Icons.Default.Place, contentDescription = null) },
            label = { Text("Overview") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.background
            )
        )
        NavigationBarItem(
            selected = (currentRoute == Screens.SEARCH),
            onClick = { navController.navigate(Screens.SEARCH) },
            icon = { Icon(Icons.Default.Search, contentDescription = null) },
            label = { Text("Search") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.background
            )
        )
        NavigationBarItem(
            selected = (currentRoute == Screens.HISTORY),
            onClick = { navController.navigate(Screens.HISTORY) },
            icon = { Icon(Icons.Default.Refresh, contentDescription = null) },
            label = { Text("History") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.background
            )
        )
    }
}

@Preview
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    Scaffold(
        topBar = {
            TopBar()
        },
        bottomBar = {
            BottomNavBar(navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screens.SEARCH,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screens.OVERVIEW) { OverviewScreen() }
            composable(Screens.SEARCH) { SearchScreen() }
            composable(Screens.HISTORY) { HistoryScreen() }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() { // Topbar from documentation with modifications
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
        ),
        title = {
            Text("Campus360")
        }
    )
}

object Screens {
    const val SEARCH = "search"
    const val OVERVIEW = "overview"
    const val HISTORY = "history"
}