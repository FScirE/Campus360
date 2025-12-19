package com.example.campus360.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.campus360.R
import com.example.campus360.domain.Location
import com.example.campus360.domain.LocationType

@Composable
fun OverviewScreen() {
    var selectedHouse by rememberSaveable { mutableStateOf<Char?>(null) }

    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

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

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Box(
            modifier = Modifier
                .pointerInput(Unit) {
                    detectTransformGestures { centroid, pan, gestureZoom, gestureRotate ->
                        scale = (scale * gestureZoom).coerceIn(1f, 4f)
                        offset += pan
                    }
                }
                .clipToBounds()
                .background(MaterialTheme.colorScheme.surface)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.4f)
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offset.x,
                        translationY = offset.y
                    )
            ) {
                Image(
                    painter = painterResource(id = R.drawable.overview),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                BuildingButton("J", Pair(97.dp, 130.dp)) { selectedHouse = 'J' }
                BuildingButton("G", Pair(170.dp, 275.dp)) { selectedHouse = 'G' }
                BuildingButton("H", Pair(130.dp, 210.dp)) { selectedHouse = 'H' }
            }
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = "Select a building to see its rooms",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier
                .padding(horizontal = 24.dp)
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
}

@Composable
fun BuildingButton(label: String, offset: Pair<Dp, Dp>, onclick: () -> Unit) {
    Button(
        onClick = onclick,
        modifier = Modifier
            .offset(x = offset.first, y = offset.second)
            .size(18.dp),
        shape = CircleShape,
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {
        Text(
            text = label,
            color = MaterialTheme.colorScheme.onPrimary,
            textAlign = TextAlign.Center,
            fontSize = 10.sp
        )
    }
}
