package com.example.campus360.ui

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fitInside
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.onPlaced
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.toSize
import com.example.campus360.R
import com.example.campus360.domain.Location
import com.example.campus360.domain.LocationType

@Composable
fun OverviewScreen() {
    var selectedHouse by rememberSaveable { mutableStateOf<Char?>(null) }

    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    var boxSize by remember { mutableStateOf(IntSize.Zero) }
    var imagePos by remember { mutableStateOf(Offset.Zero) }
    var imageSize by remember { mutableStateOf(Offset.Zero) }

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
                        scale = (scale * gestureZoom).coerceIn(1f, 3f)
                        offset += pan
                    }
                }
                .clipToBounds()
                .background(MaterialTheme.colorScheme.surface)
                .fillMaxHeight(0.4f)
                .fillMaxWidth()
                .onGloballyPositioned {
                    boxSize = it.size
                }
        ) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offset.x,
                        translationY = offset.y
                    )
            ) {
                val painter = painterResource(id = R.drawable.overview)

                // Get aspect ratios of box and image
                val imageAR = painter.intrinsicSize.width / painter.intrinsicSize.height
                val boxAR = boxSize.width / boxSize.height.toFloat()
                // Calculate the offset and size of image inside of box
                if (boxAR > imageAR) {
                    // Box has wider aspect ratio than image, gap on left and right
                    imageSize = Offset(
                        boxSize.height * imageAR,
                        boxSize.height.toFloat()
                    )
                    imagePos = Offset(
                        (boxSize.width - imageSize.x) / 2,
                        0f
                    )
                }
                else {
                    // Image has wider or same aspect ratio as box, gap on top and bottom
                    imageSize = Offset(
                        boxSize.width.toFloat(),
                        boxSize.width / imageAR
                    )
                    imagePos = Offset(
                        0f,
                        (boxSize.height - imageSize.y) / 2
                    )
                }

                Image(
                    painter = painter,
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.matchParentSize()
                )

                val jPos = getOffsetPosition(imagePos, imageSize, 0.36f, 0.34f)
                val hPos = getOffsetPosition(imagePos, imageSize, 0.45f, 0.56f)
                val gPos = getOffsetPosition(imagePos, imageSize, 0.54f, 0.72f)

                BuildingButton("J", jPos) { selectedHouse = 'J' }
                BuildingButton("H", hPos) { selectedHouse = 'H' }
                BuildingButton("G", gPos) { selectedHouse = 'G' }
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

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun BuildingButton(label: String, offset: Offset, onclick: () -> Unit) {
    val size = 20

    Button(
        onClick = onclick,
        modifier = Modifier
            .offset(
                x = (offset.x - size / 2).dp,
                y = (offset.y - size / 2).dp
            )
            .size(size.dp),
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
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
fun getOffsetPosition(offset: Offset, size: Offset, fracX: Float, fracY: Float): Offset {
    return Offset(
        (offset.x + size.x * fracX) / LocalDensity.current.density,
        (offset.y + size.y * fracY) / LocalDensity.current.density
    )
}
