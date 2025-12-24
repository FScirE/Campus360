package com.example.campus360.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campus360.domain.Location
import com.example.campus360.domain.LocationType
import com.example.campus360.domain.LocationsDataQuery
import com.example.campus360.ui.FilterDropdown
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
            //.background(Color(0xfff2f2f2)) // Use color theme later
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

    val locations = LocationsDataQuery.getAllLocations()
    val searchSuggestions = LocationsDataQuery.getFilteredLocations(
        nameFilter = searchField.text,
        typeFilter = typeFilter,
        houseFilter = houseFilter,
        floorFilter = floorFilter,
    ).map { it.name }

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
                modifier = Modifier.size(32.dp)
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
                    val target =
                        locations.find { it.name.equals(searchField.text, ignoreCase = true) }
                    if (target != null && searchSuggestions.any {
                        it.equals(searchField.text, ignoreCase = true)
                    })
                        navigateCallback(target)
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
                    isRoom = it.type == LocationType.ROOM,
                    icon = it.type.icon,
                    onClick = { navigateCallback(it) }
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FiltersPopup(
    open: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (LocationType?, Char?, Int?) -> Unit,
    type: LocationType? = null,
    house: Char? = null,
    floor: Int? = null,
) {
    var typeInput = type
    var houseInput = house
    var floorInput = floor

    var typeExpanded by remember { mutableStateOf(false) }
    var houseExpanded by remember { mutableStateOf(false) }
    var floorExpanded by remember { mutableStateOf(false) }


    if (open) {
        BasicAlertDialog(
            onDismissRequest = onDismiss,
            modifier = Modifier.fillMaxHeight()
        ) {
            Surface(
                modifier = Modifier
                    .wrapContentWidth()
                    .wrapContentHeight(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.background
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(12.dp)
                ) {
                    Text(
                        text = "Select filters",
                        color = MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.align(Alignment.Start)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Type input
                    FilterDropdown(
                        label = "Type",
                        selected = typeInput,
                        expanded = typeExpanded,
                        onExpandedChange = { typeExpanded = it },
                        onDismissRequest = { typeExpanded = false },
                        onDropdownItemClick = {
                            typeInput = it
                            typeExpanded = false
                        },
                        options = LocationType.entries.toList(),
                        toString = { return@FilterDropdown it?.text ?: "Any" }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // House input
                    FilterDropdown(
                        label = "House",
                        selected = houseInput,
                        expanded = houseExpanded,
                        onExpandedChange = { houseExpanded = it },
                        onDismissRequest = { houseExpanded = false },
                        onDropdownItemClick = {
                            houseInput = it
                            houseExpanded = false
                        },
                        options = listOf('A', 'B', 'C', 'D', 'G', 'H', 'J'),
                        toString = { return@FilterDropdown it?.toString() ?: "Any" }
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Floor input
                    FilterDropdown(
                        label = "Floor",
                        selected = floorInput,
                        expanded = floorExpanded,
                        onExpandedChange = { floorExpanded = it },
                        onDismissRequest = { floorExpanded = false },
                        onDropdownItemClick = {
                            floorInput = it
                            floorExpanded = false
                        },
                        options = listOf(1, 2, 3, 4, 5),
                        toString = { return@FilterDropdown it?.toString() ?: "Any" }
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(
                            onClick = onDismiss,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.onBackground,
                                contentColor = MaterialTheme.colorScheme.onSurface
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Cancel")
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        TextButton(
                            onClick = { onConfirm(typeInput, houseInput, floorInput) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondary,
                                contentColor = MaterialTheme.colorScheme.onSecondary
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Confirm")
                        }
                    }
                }
            }
        }
    }
}
