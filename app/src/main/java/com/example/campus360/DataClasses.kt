package com.example.campus360

enum class LocationType {
    ROOM,
    POI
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
