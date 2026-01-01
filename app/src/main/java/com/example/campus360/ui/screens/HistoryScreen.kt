package com.example.campus360.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import com.example.campus360.domain.location.LocationType
import com.example.campus360.domain.location.LocationsDataQuery
import com.example.campus360.ui.RoomItemCard

@Preview
@Composable
fun HistoryScreen() {
    val history = LocationsDataQuery.getAllLocations()

    LazyColumn (
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
            .padding(all = 24.dp)
    ) {
        item {
            Text(
                text = "Previously Visited Rooms",
                style = MaterialTheme.typography.titleMedium,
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
                floor = it.floor,
                isRoom = it.type == LocationType.ROOM,
                icon = it.type.icon,
                onClick = { println("Clicked on room: ${it.name}") } //placeholder until merged
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }

}