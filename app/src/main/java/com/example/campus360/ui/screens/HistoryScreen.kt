package com.example.campus360.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import com.example.campus360.domain.location.LocationType
import com.example.campus360.domain.location.LocationsDataQuery
import com.example.campus360.ui.HistoryItemCard
import com.example.campus360.ui.RoomItemCard
import com.example.campus360.domain.history.HistoryQuery


@Composable
fun HistoryScreen(
    // ADD: onClick parameter
) {
    val context = LocalContext.current
    val history = HistoryQuery.getHistory(context)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ) {
        Spacer(Modifier.height(24.dp))

        Text(
            text = "Previously Searched Paths",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.Top,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            items(history.reversed()) { it ->
                HistoryItemCard(
                    fromRoomName = it.fromLocation,
                    toRoomName = it.toLocation,
                    pathTime = it.pathTime,
                    onClick = { println("Clicked on history item") }
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}