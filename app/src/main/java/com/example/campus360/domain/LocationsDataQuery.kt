package com.example.campus360.domain

import com.example.campus360.data.LocationsData
import kotlin.math.floor

object LocationsDataQuery {
    fun getAllLocations(): List<Location> {
        return LocationsData.getLocations()
    }

    fun getPOIs(): List<Location> {
        return LocationsData.getLocations().filter {
            it.type != LocationType.ROOM
        }
    }

    fun getFilteredLocations(
        nameFilter: String? = null,
        houseFilter: Char? = null,
        floorFilter: Int? = null,
        emptyDefault: Boolean = false
    ): List<Location> {
        if (
            emptyDefault &&
            nameFilter == null &&
            houseFilter == null &&
            floorFilter == null
        )
            return emptyList()
        return LocationsData.getLocations().filter {
            (nameFilter == null || it.name.contains(nameFilter, ignoreCase = true)) &&
            (houseFilter == null || it.house == houseFilter) &&
            (floorFilter == null || it.floor == floorFilter)
        }
    }
}