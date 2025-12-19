package com.example.campus360.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import com.example.campus360.domain.Location
import com.example.campus360.domain.LocationType

@Preview
@Composable
fun HistoryScreen() {
    val history = listOf(
        Location("J1270", LocationType.ROOM, 'J', 1),
        Location("J1630", LocationType.ROOM, 'J', 1),
        Location("G312", LocationType.ROOM, 'G', 3),
        Location("Library", LocationType.LIBRARY, 'H', 3)
    )

    LazyColumn (
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
            .padding(all = 24.dp)
    ) {
        item {
            Text(
                text = "Previously Visited Rooms",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        item {
            Spacer(Modifier.height(12.dp))
        }

        items (items = history, key = { it.name }) {
            RoomItemCard(
                roomName = it.name,
                houseName = it.house,
                isRoom = it.type == LocationType.ROOM,
                icon = it.type.icon
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }

}