package com.example.campus360.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.toLowerCase
import androidx.compose.ui.unit.dp
import com.example.campus360.domain.location.LocationType
import com.example.campus360.ui.FiltersPopup
import androidx.core.content.ContextCompat
import com.example.campus360.domain.location.Location
import com.example.campus360.domain.location.LocationsDataQuery
import com.example.campus360.domain.qr.QRUrlsDataQuery
import com.example.campus360.ui.QRScannerPopup
import com.example.campus360.ui.SearchBar

@Composable
fun SetRoomScreen(
    locationString: String,
    setStartCallback: (Location) -> Unit = {}
) {
    val goalLocation = LocationsDataQuery.getLocation(locationString)

    if (goalLocation != null) {
        Column {
            SelectedDestination(goalLocation)
            EnterRoom(setStartCallback, goalLocation)
        }
    }
    else {
        // Error screen

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.Error,
                tint = MaterialTheme.colorScheme.secondary,
                contentDescription = "Error",
                modifier = Modifier.size(48.dp)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Setting start failed",
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }

}

@Composable
fun SelectedDestination(
    goalLocation: Location
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(MaterialTheme.colorScheme.primary)
            .padding(start = 24.dp, bottom = 24.dp)
    ) {
        Text(
            text = "Selected Destination: ",
            color = MaterialTheme.colorScheme.onPrimary,
            style = MaterialTheme.typography.labelLarge
        )
        Spacer(Modifier.height(height = 4.dp))
        Text(
            text = goalLocation.name,
            color = MaterialTheme.colorScheme.onPrimary,
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

@Composable
fun EnterRoom(
    setStartCallback: (Location) -> Unit,
    goalLocation: Location
) {
    var searchQuery by remember { mutableStateOf(TextFieldValue("")) }

    var typeFilter: LocationType? by remember { mutableStateOf(null) }
    var houseFilter: Char? by remember { mutableStateOf(null) }
    var floorFilter: Int? by remember { mutableStateOf(null) }
    var filtersOpen by remember { mutableStateOf(false) }
    
    val filteredLocations = (
        if ("Outside".contains(searchQuery.text, ignoreCase = true)) listOf(Location(
            "Outside",
            LocationType.ROOM,
            'A',
            1
        )) // Add dummy location for outside
        else emptyList()
    ) + LocationsDataQuery.getFilteredLocations(
        nameFilter = searchQuery.text,
        typeFilter = typeFilter,
        houseFilter = houseFilter,
        floorFilter = floorFilter,
    )
    val searchSuggestions = filteredLocations.map { it.name }

    val context = LocalContext.current
    var qrScannerOpen by remember { mutableStateOf(false) }
    val cameraPermission = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) {
        granted ->
        if (granted)
            qrScannerOpen = true
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(bottom = 24.dp)
    ) {
        Text(
            text = "Where are you?",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )

        SearchBar(
            value = searchQuery,
            onTextFieldChange = { searchQuery = it },
            onDropdownItemClick = {
                searchQuery = TextFieldValue(
                    text = it,
                    selection = TextRange(it.length)
                )
            },
            onSearch = {
                val target = filteredLocations.find { it.name.equals(searchQuery.text, ignoreCase = true) }
                if (target != null && goalLocation.name != target.name)
                    setStartCallback(target)
                else
                    Toast.makeText(context, "Not a valid location!", Toast.LENGTH_SHORT).show()
            },
            onFiltersOpen = {
                filtersOpen = true
            },
            onClearFilters = {
                typeFilter = null
                houseFilter = null
                floorFilter = null
            },
            filtersEmpty = listOf(typeFilter, houseFilter, floorFilter).all { it == null },
            searchSuggestions = searchSuggestions,
            widthFraction = 0.8f,
            background = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
        )

        FiltersPopup(
            open = filtersOpen,
            onConfirm = { type: LocationType?, house: Char?, floor: Int? ->
                typeFilter = type
                houseFilter = house
                floorFilter = floor
                filtersOpen = false
            },
            onDismiss = { filtersOpen = false }
        )

        Box(
            contentAlignment = Alignment.Center
        ) {
            HorizontalDivider(
                thickness = 1.dp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .fillMaxWidth(0.9f)
            )

            Text(
                text = "OR",
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.background)
                    .padding(horizontal = 8.dp)
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondary,
                ),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth(0.75f)
                    .height(52.dp)
                    .border(
                        1.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clickable {
                        // From docs
                        when {
                            ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.CAMERA
                            ) == PackageManager.PERMISSION_GRANTED -> {
                                qrScannerOpen = true // Open if already given permissions
                            }

                            else -> {
                                cameraPermission.launch(Manifest.permission.CAMERA) // Request permission
                            }
                        }
                    }
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                ) {
                    Icon(
                        imageVector = Icons.Default.QrCodeScanner,
                        contentDescription = "Scan QR",
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onSecondary
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = "Scan QR Code",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(height = 12.dp))

            Text(
                text = "Each room on campus has a QR code which you can scan to identify where you are.",
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.labelSmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(0.75f)
            )
        }

        QRScannerPopup(
            open = qrScannerOpen,
            onScanned = { url ->
                val roomName = QRUrlsDataQuery.getRoom(url)
                println("Scanned Room QR: $roomName")

                val target = filteredLocations.find { it.name.equals(roomName, ignoreCase = true) }
                if (target != null && goalLocation.name != roomName)
                    setStartCallback(target)

                qrScannerOpen = false
            },
            onDismiss = { qrScannerOpen = false }
        )
    }
}