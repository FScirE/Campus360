package com.example.campus360.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.campus360.domain.location.LocationType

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

    // Uses custom logic for clicking outside, it needed fillMaxSize/fillMaxHeight for dropdowns to work
    if (open) {
        BasicAlertDialog(
            onDismissRequest = {},
            modifier = Modifier
                .fillMaxSize()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { onDismiss() }
        ) {
            Surface(
                modifier = Modifier
                    .wrapContentWidth()
                    .wrapContentHeight()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {},
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.background,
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
                        options = listOf(null) + LocationType.entries.toList(),
                        toString = { return@FilterDropdown it?.text ?: "Any" },
                        testTag = "filterType"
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
                        options = listOf(null, 'A', 'B', 'C', 'D', 'G', 'H', 'J'),
                        toString = { return@FilterDropdown it?.toString() ?: "Any" },
                        testTag = "filterHouse"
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
                        options = listOf(null, 1, 2, 3, 4, 5),
                        toString = { return@FilterDropdown it?.toString() ?: "Any" },
                        testTag = "filterFloor"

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T> FilterDropdown(
    label: String,
    selected: T,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onDismissRequest: () -> Unit,
    options: List<T>,
    onDropdownItemClick: (T) -> Unit,
    toString: (T) -> String,
    widthFraction: Float = 0.8f,
    testTag: String
) {
    Text(
        text = label,
        color = MaterialTheme.colorScheme.onSurface,
        style = MaterialTheme.typography.labelSmall,
        modifier = Modifier.fillMaxWidth(widthFraction)
    )

    Spacer(modifier = Modifier.height(4.dp))

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = onExpandedChange,
        modifier = Modifier.fillMaxWidth(widthFraction)
    ) {
        OutlinedTextField(
            value = toString(selected),
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
                .padding(bottom = 2.dp)
                .testTag(testTag),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,

                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface,

                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            )
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = onDismissRequest,
            shape = RoundedCornerShape(8.dp),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            options.forEach {
                DropdownMenuItem(
                    text = { Text(toString(it)) },
                    onClick = { onDropdownItemClick(it) },
                    colors = MenuDefaults.itemColors(
                        textColor = MaterialTheme.colorScheme.onSurface
                    ),
                    modifier = Modifier.testTag("dropdownItem_${toString(it)}")
                )

                if (options.last() != it) {
                    HorizontalDivider(
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}
