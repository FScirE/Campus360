package com.example.campus360

import android.graphics.drawable.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.VideogameAsset
import androidx.compose.ui.graphics.vector.ImageVector

enum class LocationType(val icon: ImageVector) {
    ROOM (Icons.Default.Group),
    LIBRARY (Icons.AutoMirrored.Default.MenuBook),
    SPACE_LAB (Icons.Default.VideogameAsset),
    CAFETERIA (Icons.Default.Restaurant),
    STUDENT_CAFE (Icons.Default.LocalCafe),
    MULTISALEN (Icons.Default.Groups)
}

class Location (
    val name: String,
    val type: LocationType,
    house: Char,
    floor: Int
) {
    val house = if (house.uppercaseChar() in arrayOf('A', 'B', 'C', 'D', 'G', 'H', 'J')) house.uppercaseChar() else 'J'
    val floor = if (floor in 1..5) floor else 0
}
