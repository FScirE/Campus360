package com.example.campus360.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActionScope
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

// Search bar with search suggestion dropdown inspired by https://stackoverflow.com/questions/79787109/how-to-create-a-searchable-dropdown-autocomplete-textfield-in-jetpack-compose-wi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    value: TextFieldValue,
    onTextFieldChange: (TextFieldValue) -> Unit,
    onDropdownItemClick: (String) -> Unit = {},
    onSearch: () -> Unit = {},
    searchSuggestions: List<String> = emptyList(),
    widthFraction: Float = 0.75f,
    background: Color = MaterialTheme.colorScheme.background
) {
    var isFocused by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = isFocused,
        onExpandedChange = {},
        modifier = Modifier.fillMaxWidth(widthFraction)
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onTextFieldChange,
            placeholder = { Text("Search for a room...") },
            leadingIcon = { Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                modifier = Modifier.clickable { onSearch() }
            )},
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
                .padding(bottom = 2.dp),
            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { onSearch() })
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
                    onClick = { onDropdownItemClick(it) },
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
