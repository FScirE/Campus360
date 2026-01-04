package com.example.campus360.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campus360.domain.location.Location
import com.example.campus360.domain.location.LocationType
import com.example.campus360.domain.location.LocationsDataQuery
import com.example.campus360.ui.FiltersPopup
import com.example.campus360.ui.RoomItemCard
import com.example.campus360.ui.SearchBar

@Preview
@Composable
fun SearchScreen(
    navigateCallback: (Location) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = 1.dp)
    ) {
        HeaderSection(navigateCallback)
        PopularSection(navigateCallback)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeaderSection(
    navigateCallback: (Location) -> Unit
) {
    var searchField by remember { mutableStateOf(TextFieldValue("")) }

    var typeFilter: LocationType? by remember { mutableStateOf(null) }
    var houseFilter: Char? by remember { mutableStateOf(null) }
    var floorFilter: Int? by remember { mutableStateOf(null) }

    val filteredLocations = LocationsDataQuery.getFilteredLocations(
        nameFilter = searchField.text,
        typeFilter = typeFilter,
        houseFilter = houseFilter,
        floorFilter = floorFilter,
    )
    val searchSuggestions = filteredLocations.map { it.name }

    var filtersOpen by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.35f)
            .background(MaterialTheme.colorScheme.primary)
            .padding(bottom = 24.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Campus360 logo",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier
                    .size(32.dp)
                    .testTag("logo")
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = "Campus360",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Where do you want to go?",
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            val context = LocalContext.current
            SearchBar(
                value = searchField,
                onTextFieldChange = { searchField = it },
                onDropdownItemClick = {
                    searchField = TextFieldValue(
                        text = it,
                        selection = TextRange(it.length) // Set cursor to end
                    )
                },
                onSearch = {
                    val target = filteredLocations.find { it.name.equals(searchField.text, ignoreCase = true) }
                    if (target != null)
                        navigateCallback(target)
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
                widthFraction = 0.8f
            )
        }

        FiltersPopup(
            open = filtersOpen,
            onConfirm = {
                type: LocationType?, house: Char?, floor: Int? ->
                typeFilter = type
                houseFilter = house
                floorFilter = floor
                filtersOpen = false
            },
            onDismiss = { filtersOpen = false }
        )
    }
}

@Composable
fun PopularSection(
    navigateCallback: (Location) -> Unit
) {
    val popularRooms = LocationsDataQuery.getPOIs()

    Column(
       modifier = Modifier
           .fillMaxSize()
           .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Popular Areas",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
        ) {
            items(items = popularRooms, key = { it.name }) {
                RoomItemCard(
                    roomName = it.name,
                    houseName = it.house,
                    floor = it.floor,
                    isRoom = it.type == LocationType.ROOM,
                    icon = it.type.icon,
                    onClick = { navigateCallback(it) },
                    testTag = "popularRoom_${it.name}"
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
