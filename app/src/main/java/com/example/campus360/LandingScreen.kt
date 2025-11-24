package com.example.campus360

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.List
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon

@Composable
fun LandingScreen(modifier: Modifier = Modifier) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            val navItems = listOf("Explore", "Search", "History")
            val bottomIcons = listOf(Icons.Rounded.MoreVert, Icons.Rounded.Search, Icons.Rounded.List)



            NavigationBar() {
                navItems.forEachIndexed { index, value ->
                    NavigationBarItem(
                        selected = false, //todo later
                        onClick = {/* Add later */ },
                        icon = {
                            Icon(
                                imageVector = bottomIcons[index],
                                contentDescription = value)},
                        label = { Text(value) }
                    )
                }
            }
        },
        topBar = { Text(text = "top Bar") })
    { innerPadding ->
        Screen(modifier = Modifier.padding(innerPadding))
    }
}


        @Composable
fun Screen(modifier: Modifier = Modifier) {
}