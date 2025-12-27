package com.example.campus360.domain.graph

import com.example.campus360.data.Graph

object GraphQuery {
    fun getNodeFromLocationName(locationName: String): Node? {
        return Graph.getNodes().find {
            it.locationNames.any { name -> name.equals(locationName, ignoreCase = true) }
        }
    }

    fun navigate(
        fromLocationName: String,
        toLocationName: String
    ): List<Edge>? {
        val fromNodes = getNodeFromLocationName(fromLocationName)
        val toNodes = getNodeFromLocationName(toLocationName)
        val edges = Graph.getEdges()

        // Navigation logic

        return null // Navigation failed
    }
}
