package com.example.campus360

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.material3.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*


@Composable
fun HistoryScreen() {
    Column(
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
    ) {
        PaddingValues(

        )
        Text(
            text = "Previously Visited Rooms",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .padding(16.dp),
        )
        Text(
            "Element"
        )
    }

}