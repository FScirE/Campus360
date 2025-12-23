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
    ): Location {
        return LocationsData.getLocations().first { it.name == name }
    }
}