package com.example.campus360

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.material3.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*

@Preview
@Composable
fun HistoryScreen() {
    Column(
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
            .padding(all = 16.dp)
    ) {
        Text(
            text = "Previously Visited Rooms",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(16.dp))
        RoomItemCard("J1270", houseName = "J", roomType = "room")
        Spacer(modifier = Modifier.height(16.dp))
        RoomItemCard("J1630", houseName = "J", roomType = "room")
        Spacer(modifier = Modifier.height(16.dp))
        RoomItemCard("G312", houseName = "G", roomType = "room")
        Spacer(modifier = Modifier.height(16.dp))
        RoomItemCard("Library", houseName = "H", roomType = "poi")
    }

}