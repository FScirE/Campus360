package com.example.campus360

import com.example.campus360.data.Graph
import com.example.campus360.domain.graph.Edge
import com.example.campus360.domain.graph.GraphQuery
import com.example.campus360.domain.graph.NavDrawables
import com.example.campus360.domain.graph.Node
import io.mockk.every
import io.mockk.mockkObject
import io.mockk.unmockkObject
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

class GraphUnitTests {
    val mockNodes = listOf(
        Node("N1", listOf("0", "1", "2"), 1),
        Node("N2", listOf(), 1),
        Node("N3", listOf("4", "5"), 1),
        Node("N4", listOf("6", "7", "8"), 1),
        Node("N5", listOf("9"), 1),
        Node("N6", listOf("11"), 2) // Disconnected node
    )

    val mockEdges = listOf(
        Edge(mockNodes[0], mockNodes[1], 1, NavDrawables.LIBRARY, ""),
        Edge(mockNodes[1], mockNodes[2], 2, NavDrawables.LIBRARY, ""),
        Edge(mockNodes[1], mockNodes[3], 4, NavDrawables.LIBRARY, ""),
        Edge(mockNodes[2], mockNodes[4], 2, NavDrawables.LIBRARY, ""),
        Edge(mockNodes[3], mockNodes[4], 1, NavDrawables.LIBRARY, ""),

        Edge(mockNodes[4], mockNodes[3], 1, NavDrawables.LIBRARY, ""),
        Edge(mockNodes[3], mockNodes[1], 4, NavDrawables.LIBRARY, ""),
        Edge(mockNodes[3], mockNodes[0], 1, NavDrawables.LIBRARY, "")
    )

    @Before
    fun beforeTests() {
        mockkObject(Graph)
        every { Graph.getNodes() } returns mockNodes
        every { Graph.getEdges() } returns mockEdges
    }

    @After
    fun afterTests() {
        unmockkObject(Graph)
    }

    // Test GraphQuery

    @Test
    fun test_getNode() {
        val result = GraphQuery.getNodeFromLocationName("8")
        assertEquals(mockNodes[3], result)
    }

    @Test
    fun test_getNodeEmpty() {
        val result = GraphQuery.getNodeFromLocationName("10")
        assertEquals(null, result)
    }

    @Test
    fun test_getPathEmpty() {
        val result = GraphQuery.getPathTime(emptyList())
        assertEquals("", result)
    }

    @Test
    fun test_getPathTime() {
        val path = listOf(
            mockEdges[6],
            mockEdges[0],
            mockEdges[2],
            mockEdges[4]
        )

        // Tests if it gets correct time with both minutes and seconds
        val resultMinutesAndSeconds = GraphQuery.getPathTime(
            path,
            0,
            15
        )
        assertEquals("2m 30s", resultMinutesAndSeconds)

        // Time with only seconds, 0 minutes
        val resultOnlySeconds = GraphQuery.getPathTime(
            path,
            1,
            6
        )
        assertEquals("36s", resultOnlySeconds)

        // Time with only minutes, 0 seconds
        val resultOnlyMinutes = GraphQuery.getPathTime(
            path,
            2,
            24
        )
        assertEquals("2m", resultOnlyMinutes)
    }

    @Test
    fun test_getPathTimeWithNull() {
        val path = listOf(
            null,
            mockEdges[6],
            mockEdges[0],
            mockEdges[2],
            null,
            null,
            mockEdges[4],
            null,
            null
        )

        val result = GraphQuery.getPathTime(
            path,
            0,
            15
        )
        assertEquals("2m 30s", result)

        // Path with only null
        val resultOnlyNull = GraphQuery.getPathTime(
            path,
            7,
            11
        )
        assertEquals("fast", resultOnlyNull)
    }

    @Test
    fun test_navigation() {
        // Chooses the best option in an intersection
        val resultStraight = GraphQuery.navigate("0", "9")
        assertEquals(listOf(
            mockEdges[0],
            mockEdges[1],
            mockEdges[3]
        ), resultStraight)

        // Takes a detour (more steps) to minimize distance
        val resultDetour = GraphQuery.navigate("7", "5")
        assertEquals(listOf(
            mockEdges[7],
            mockEdges[0],
            mockEdges[1]
        ), resultDetour)
    }

    @Test
    fun test_navigationImpossible() {
        val result = GraphQuery.navigate("2", "11")
        assertEquals(null, result)
    }
}
