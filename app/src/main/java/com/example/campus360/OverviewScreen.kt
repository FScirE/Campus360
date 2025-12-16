package com.example.campus360

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview
@Composable
fun OverviewScreen() {
    var selectedHouse by rememberSaveable { mutableStateOf<Char?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Card(
            modifier = Modifier
                .size(400.dp)
                .border(2.dp , color = Color.LightGray),
            shape = RoundedCornerShape(10.dp)
        ) {
            Box {
                Image(
                    painter = painterResource(id = R.drawable.overview),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Button(
                    onClick = { selectedHouse = 'J' },
                    modifier = Modifier
                        .offset(x = 97.dp, y = 130.dp)
                        .size(18.dp),
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        "J",
                        color = MaterialTheme.colorScheme.onPrimary,
                        textAlign = TextAlign.Center,
                        fontSize = 10.sp
                    )
                }
                Button(
                    onClick = { selectedHouse = 'G' },
                    modifier = Modifier
                        .offset(x = 170.dp, y = 275.dp)
                        .size(18.dp),
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        "G",
                        color = MaterialTheme.colorScheme.onPrimary,
                        textAlign = TextAlign.Center,
                        fontSize = 10.sp
                    )
                }
                Button(
                    onClick = { selectedHouse = 'H' },
                    modifier = Modifier
                        .offset(x = 130.dp, y = 210.dp)
                        .size(18.dp),
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(
                        "H",
                        color = MaterialTheme.colorScheme.onPrimary,
                        textAlign = TextAlign.Center,
                        fontSize = 10.sp
                    )
                }
            }
        }
        Text(
            "Select a building to view rooms",
            fontSize = 10.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
    //Just testing on how UI will look, add all rooms into either a data class or something.
    val locations = listOf(
        Location("J1270", LocationType.ROOM, 'J', 1),
        Location("J1310", LocationType.ROOM, 'J', 1),
        Location("J1420", LocationType.ROOM, 'J', 1),
        Location("J1630", LocationType.ROOM, 'J', 1),
        Location("J1740", LocationType.ROOM, 'J', 1),
        Location("J1870", LocationType.ROOM, 'J', 1),

        Location("G323", LocationType.ROOM, 'G', 3),
        Location("G321", LocationType.ROOM, 'G', 3),

        Location("H321", LocationType.ROOM, 'H', 3),
        Location("H323", LocationType.ROOM, 'H', 3),

        Location("Library", LocationType.LIBRARY, 'H', 3)
    )

    val filteredLocation = if (selectedHouse != null) {
        locations.filter { it.house == selectedHouse }
    } else {
        emptyList()
    }

    LazyColumn(
        modifier = Modifier
            .padding(top = 450.dp)
            .padding(horizontal = 16.dp)
            .fillMaxSize()
    ) {
        items(filteredLocation, key = { it.name }) {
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
