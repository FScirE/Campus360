package com.example.campus360.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.MenuItemColors
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campus360.domain.Location
import com.example.campus360.domain.LocationType
import com.example.campus360.domain.LocationsDataQuery
import kotlin.math.exp

@Preview
@Composable
fun SearchScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            //.background(Color(0xfff2f2f2)) // Use color theme later
    ) {
        HeaderSection()
        PopularSection()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeaderSection() {
    var searchField by remember { mutableStateOf(TextFieldValue("")) }

    var typeFilter: LocationType? by remember { mutableStateOf(null) }
    var houseFilter: Char? by remember { mutableStateOf(null) }
    var floorFilter: Int? by remember { mutableStateOf(null) }

    val searchSuggestions = LocationsDataQuery.getFilteredLocations(
        nameFilter = searchField.text,
        typeFilter = typeFilter,
        houseFilter = houseFilter,
        floorFilter = floorFilter,
    ).map { it.name }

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

            // Search bar with search suggestion dropdown
            // Inspired by https://stackoverflow.com/questions/79787109/how-to-create-a-searchable-dropdown-autocomplete-textfield-in-jetpack-compose-wi

            var isFocused by remember { mutableStateOf(false) }

            ExposedDropdownMenuBox(
                expanded = isFocused,
                onExpandedChange = {}
            ) {
                OutlinedTextField(
                    value = searchField,
                    onValueChange = { searchField = it },
                    placeholder = { Text("Search for a room...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = MaterialTheme.colorScheme.background,
                        focusedContainerColor = MaterialTheme.colorScheme.background,
                        errorContainerColor = MaterialTheme.colorScheme.background,

                        focusedTextColor = MaterialTheme.colorScheme.onSurface,
                        unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                        errorTextColor = MaterialTheme.colorScheme.onSurface,

                        unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),
                        focusedPlaceholderColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),

                        focusedLeadingIconColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),
                        unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),
                        errorLeadingIconColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),

                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        errorIndicatorColor = Color.Red
                    ),
                    shape = RoundedCornerShape(8.dp),
                    singleLine = true,
                    isError = searchSuggestions.isEmpty(),
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryEditable)
                        .onFocusChanged { isFocused = it.isFocused }
                        .padding(bottom = 2.dp)
                )

                ExposedDropdownMenu(
                    expanded = isFocused && !searchSuggestions.isEmpty() /*&& searchQuery != ""*/,
                    onDismissRequest = {},
                    shape = RoundedCornerShape(8.dp),
                    containerColor = MaterialTheme.colorScheme.background
                ) {
                    searchSuggestions.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = { searchField = TextFieldValue(
                                text = it,
                                selection = TextRange(it.length) // Set cursor to end
                            )},
                            colors = MenuDefaults.itemColors(
                                textColor = MaterialTheme.colorScheme.onSurface
                            )
                        )

                        if (searchSuggestions.last() != it) {
                            HorizontalDivider(
                                thickness = 1.dp,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PopularSection() {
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
                    onClick = { println("Clicked on room: ${it.name}") } //placeholder until merged
                )

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
