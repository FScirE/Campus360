package com.example.campus360

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun SearchScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xfff2f2f2)) // Use color theme later
    ) {
        HeaderSection()
        PopularSection()
    }
}

@Composable
fun HeaderSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.4f)
            .background(Color(0xff0055a5))
    ) {
        Icon(
            imageVector = Icons.Default.LocationOn,
            contentDescription = "Campus360 logo",
            tint = Color(0xffffffff), // Use color theme later
            modifier = Modifier.size(32.dp)
        )

        Text(
            text = "Campus360",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xffffffff) // Use color theme later
        )

        Text(
            text = "Where do you want to do?",
            color = Color(0xffffffff) // Use color theme later
        )

        TextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Search for a room...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        )
    }
}

@Composable
fun PopularSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
    ) {

    }
}
