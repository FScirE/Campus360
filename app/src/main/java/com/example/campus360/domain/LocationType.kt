package com.example.campus360.domain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Room
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.ui.graphics.vector.ImageVector

enum class LocationType(val icon: ImageVector, val text: String) {
    ROOM (Icons.Default.Room, "Room"),
    GROUP_ROOM (Icons.Default.Group, "Group room"),
    LIBRARY (Icons.AutoMirrored.Default.MenuBook, "Library"),
    SPACE_LAB (Icons.Default.VideogameAsset, "Space lab"),
    CAFETERIA (Icons.Default.Restaurant, "Cafeteria"),
    MULTISALEN (Icons.Default.Groups, "Multisalen")
}