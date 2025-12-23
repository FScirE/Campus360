package com.example.campus360.ui.screens

import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.campus360.R
import com.example.campus360.domain.Location
import com.example.campus360.domain.LocationType
import com.example.campus360.domain.LocationsDataQuery
import com.example.campus360.ui.RoomItemCard

@Composable
fun OverviewScreen(
    navigateCallback: (Location) -> Unit = {}
) {
    var selectedHouse by rememberSaveable { mutableStateOf<Char?>(null) }

    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    var boxSize by remember { mutableStateOf(IntSize.Zero) }
    var imagePos by remember { mutableStateOf(Offset.Zero) }
    var imageSize by remember { mutableStateOf(Offset.Zero) }

    val locations = LocationsDataQuery.getFilteredLocations(houseFilter = selectedHouse, emptyDefault = true)

    val specialLocations = mapOf(
        LocationType.MULTISALEN to Offset(0.35f, 0.2f),
        LocationType.SPACE_LAB to Offset(0.38f, 0.31f),
        LocationType.CAFETERIA to Offset(0.35f, 0.38f),
        LocationType.LIBRARY to Offset(0.41f, 0.55f),
        LocationType.STUDENT_CAFE to Offset(0.48f, 0.58f)
    )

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
                    .clickable (
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        selectedHouse = null
                    }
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

                // Draw icons for POI's in selected house
                for (item in locations.filter { it.type != LocationType.ROOM && it.type != LocationType.GROUP_ROOM }) {
                    val pos = getOffsetPosition(imagePos, imageSize, specialLocations[item.type]!!.x, specialLocations[item.type]!!.y)
                    POIIcon(item.type.icon, pos, scale)
                }

                val jPos = getOffsetPosition(imagePos, imageSize, 0.36f, 0.34f)
                val hPos = getOffsetPosition(imagePos, imageSize, 0.45f, 0.56f)
                val gPos = getOffsetPosition(imagePos, imageSize, 0.54f, 0.72f)

                if (selectedHouse != 'J') BuildingButton("J", jPos, scale) { selectedHouse = 'J' }
                if (selectedHouse != 'H') BuildingButton("H", hPos, scale) { selectedHouse = 'H' }
                if (selectedHouse != 'G') BuildingButton("G", gPos, scale) { selectedHouse = 'G' }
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
            items(locations, key = { it.name }) {
                RoomItemCard(
                    roomName = it.name,
                    houseName = it.house,
                    isRoom = it.type == LocationType.ROOM,
                    icon = it.type.icon,
                    onClick = { navigateCallback(it) }
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun BuildingButton(label: String, offset: Offset, scale: Float, onclick: () -> Unit) {
    val size = 24

    Button(
        onClick = onclick,
        modifier = Modifier
            .offset(
                x = (offset.x - size / 2).dp,
                y = (offset.y - size / 2).dp
            )
            .size(size.dp)
            .scale(1 / scale),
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
fun POIIcon(icon: ImageVector, offset: Offset, scale: Float) {
    val size = 20

    androidx.compose.material3.Icon(
        imageVector = icon,
        contentDescription = "POI",
        modifier = Modifier
            .offset(
                x = (offset.x - size / 2).dp,
                y = (offset.y - size / 2).dp
            )
            .size(size.dp)
            .scale(1 / scale),
        tint = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun getOffsetPosition(offset: Offset, size: Offset, fracX: Float, fracY: Float): Offset {
    return Offset(
        (offset.x + size.x * fracX) / LocalDensity.current.density,
        (offset.y + size.y * fracY) / LocalDensity.current.density
    )
}
