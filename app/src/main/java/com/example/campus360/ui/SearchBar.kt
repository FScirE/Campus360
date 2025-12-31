package com.example.campus360.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActionScope
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterAlt
import androidx.compose.material.icons.filled.FilterAltOff
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

// Search bar with search suggestion dropdown inspired by https://stackoverflow.com/questions/79787109/how-to-create-a-searchable-dropdown-autocomplete-textfield-in-jetpack-compose-wi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    // Text input params
    value: TextFieldValue,
    onTextFieldChange: (TextFieldValue) -> Unit,
    onSearch: () -> Unit = {},
    // Search suggestion params
    onDropdownItemClick: (String) -> Unit = {},
    searchSuggestions: List<String>? = null, // null or not determines if it has search suggestions enabled
    // Filter params
    onFiltersOpen: (() -> Unit)? = null, // null or not determines if it has filtering enabled
    onClearFilters: () -> Unit = {},
    filtersEmpty: Boolean = true,
    // Style params
    widthFraction: Float = 0.75f,
    background: Color = MaterialTheme.colorScheme.background,
    border: BorderStroke = BorderStroke(0.dp, Color.Transparent)
) {
    var isFocused by remember { mutableStateOf(false) }

    val isError = searchSuggestions != null && searchSuggestions.isEmpty()

    ExposedDropdownMenuBox(
        expanded = isFocused,
        onExpandedChange = {},
        modifier = Modifier.fillMaxWidth(widthFraction)
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onTextFieldChange,
            placeholder = { Text("Search for a room...") },
            leadingIcon = {
                IconButton(onClick = { onSearch() }) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search"
                    )
                }
            },
            trailingIcon = {
                if (onFiltersOpen != null) {
                    if (filtersEmpty) {
                        IconButton(onClick = { onFiltersOpen() }) {
                            Icon(
                                imageVector = Icons.Default.FilterAlt,
                                contentDescription = "Filter"
                            )
                        }
                    }
                    else {
                        IconButton(onClick = { onClearFilters() }) {
                            Icon(
                                imageVector = Icons.Default.FilterAltOff,
                                contentDescription = "Clear filters"
                            )
                        }
                    }
                }
            },
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = background,
                focusedContainerColor = background,
                errorContainerColor = background,

                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                errorTextColor = MaterialTheme.colorScheme.onSurface,

                unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),
                focusedPlaceholderColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),

                focusedLeadingIconColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),
                unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),
                errorLeadingIconColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),

                focusedTrailingIconColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),
                unfocusedTrailingIconColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),
                errorTrailingIconColor = MaterialTheme.colorScheme.onSurface.copy(0.8f),

                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Red
            ),
            shape = RoundedCornerShape(8.dp),
            singleLine = true,
            isError = isError,
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryEditable)
                .onFocusChanged { isFocused = it.isFocused }
                .fillMaxWidth()
                .padding(bottom = 2.dp)
                .testTag("searchField")
                .border(
                    if (isError) BorderStroke(0.dp, Color.Transparent)
                    else border,
                    RoundedCornerShape(8.dp)),
            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { onSearch() })
        )

        ExposedDropdownMenu(
            expanded = isFocused && (searchSuggestions != null && !searchSuggestions.isEmpty()) /*&& searchQuery != ""*/,
            onDismissRequest = {},
            shape = RoundedCornerShape(8.dp),
            containerColor = background
        ) {
            searchSuggestions?.forEach {
                DropdownMenuItem(
                    text = { Text(it) },
                    onClick = { onDropdownItemClick(it) },
                    colors = MenuDefaults.itemColors(
                        textColor = MaterialTheme.colorScheme.onSurface
                    ),
                    modifier = Modifier.testTag("searchSuggestion_$it")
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
