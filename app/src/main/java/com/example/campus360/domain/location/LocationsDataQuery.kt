package com.example.campus360.domain.location

import com.example.campus360.data.LocationsData

object LocationsDataQuery {
    fun getAllLocations(): List<Location> {
        return LocationsData.getLocations()
    }

    fun getPOIs(): List<Location> {
        return LocationsData.getLocations().filter {
            it.type != LocationType.ROOM && it.type != LocationType.GROUP_ROOM
        }
    }

    fun getFilteredLocations(
        nameFilter: String? = null,
        typeFilter: LocationType? = null,
        houseFilter: Char? = null,
        floorFilter: Int? = null,
        emptyDefault: Boolean = false
    ): List<Location> {
        if (emptyDefault && listOf(nameFilter, typeFilter, houseFilter, floorFilter).all { it == null })
            return emptyList()
        return LocationsData.getLocations().filter {
            (nameFilter == null || it.name.contains(nameFilter, ignoreCase = true)) &&
            (typeFilter == null || it.type == typeFilter) &&
            (houseFilter == null || it.house == houseFilter) &&
            (floorFilter == null || it.floor == floorFilter)
        }
    }

    fun getLocation(
        name: String
    ): Location? {
        return LocationsData.getLocations().find { it.name.equals(name, ignoreCase = true) }
    }
}