package com.example.campus360

import com.example.campus360.data.LocationsData
import com.example.campus360.domain.location.Location
import com.example.campus360.domain.location.LocationType
import com.example.campus360.domain.location.LocationsDataQuery
import io.mockk.MockK
import io.mockk.every
import io.mockk.mockkObject
import io.mockk.unmockkObject
import org.junit.After
import org.junit.Test

import org.junit.Assert.*
import org.junit.Before

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class LocationsDataUnitTests {
    val mockLocations = listOf(
        Location("H321", LocationType.ROOM, 'H', 2),
        Location("Cafeteria", LocationType.CAFETERIA, 'J', 1),
        Location("Student Cafeteria", LocationType.CAFETERIA, 'H', 2),
        Location("G332", LocationType.ROOM, 'G', 3),
        Location("G312", LocationType.ROOM, 'G', 3),
        Location("J1640", LocationType.ROOM, 'J', 1),
    )

    @Before
    fun beforeTests() {
        mockkObject(LocationsData)
        every { LocationsData.getLocations() } returns mockLocations
    }

    @After
    fun afterTests() {
        unmockkObject(LocationsData)
    }

    // Test LocationsDataQuery

    @Test
    fun test_getAllLocations() {
        val result = LocationsDataQuery.getAllLocations()
        assertEquals(mockLocations, result)
    }

    @Test
    fun test_getPOIs() {
        val result = LocationsDataQuery.getPOIs()
        assertEquals(listOf(
            mockLocations[1],
            mockLocations[2]
        ), result)
    }

    @Test
    fun test_getFilteredEmpty() {
        // Test default
        val resultDefault = LocationsDataQuery.getFilteredLocations()
        assertEquals(mockLocations, resultDefault)

        // Test with default as empty
        val resultEmptyDefault = LocationsDataQuery.getFilteredLocations(
            emptyDefault = true
        )
        assertEquals(emptyList<Location>(), resultEmptyDefault)
    }

    @Test
    fun test_getFilteredSingles() {
        // Filter by only name
        val resultFilterName = LocationsDataQuery.getFilteredLocations(
            nameFilter = "32"
        )
        assertEquals(listOf(
            mockLocations[0],
            mockLocations[3]
        ), resultFilterName)

        // Filter by only type
        val resultFilterType = LocationsDataQuery.getFilteredLocations(
            typeFilter = LocationType.CAFETERIA
        )
        assertEquals(listOf(
            mockLocations[1],
            mockLocations[2]
        ), resultFilterType)

        // Filter by house
        val resultFilterHouse = LocationsDataQuery.getFilteredLocations(
            houseFilter = 'C'
        )
        assertEquals(emptyList<Location>(), resultFilterHouse)

        // Filter by only floor
        val resultFilterFloor = LocationsDataQuery.getFilteredLocations(
            floorFilter = 1
        )
        assertEquals(listOf(
            mockLocations[1],
            mockLocations[5]
        ), resultFilterFloor)
    }

    @Test
    fun test_getFilteredCombinations() {
        // Filter by both name and floor
        val resultFilterNameFloor = LocationsDataQuery.getFilteredLocations(
            nameFilter = "1",
            floorFilter = 3
        )
        assertEquals(listOf(
            mockLocations[4]
        ), resultFilterNameFloor)

        // Filter by both type and house
        val resultFilterTypeHouse = LocationsDataQuery.getFilteredLocations(
            typeFilter = LocationType.CAFETERIA,
            houseFilter = 'G'
        )
        assertEquals(emptyList<Location>(), resultFilterTypeHouse)
    }

    @Test
    fun test_getLocation() {
        val result = LocationsDataQuery.getLocation("h321") // Case insensitive
        assertEquals(mockLocations[0], result)

        // Try to get location that does not exist
        val resultNotExists = LocationsDataQuery.getLocation("Hello World!")
        assertEquals(null, resultNotExists)
    }
}
