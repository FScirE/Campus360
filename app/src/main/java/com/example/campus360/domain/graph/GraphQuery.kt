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
        val fromNode = getNodeFromLocationName(fromLocationName)
        val toNode = getNodeFromLocationName(toLocationName)
        val edges = Graph.getEdges()
        val nodes = Graph.getNodes()

        // Navigation logic - Dijkstra's
        var currentNode = fromNode ?: return null
        val visitedNodes = mutableListOf<Node>()
        val unvisitedNodes = nodes.toMutableList()
        val dist = mutableMapOf<Node, Int>()
        val previousEdges = mutableMapOf<Node, Edge?>()

        nodes.forEach { previousEdges[it] = null }
        nodes.forEach { dist[it] = 9999 }
        dist[currentNode] = 0

        while (unvisitedNodes.isNotEmpty()) {
            // Set current to shortest dist that is not yet visited (will be unchanged first iteration)
            var smallestDistance = 9999
            for (node in unvisitedNodes) {
                val nodeDistance = dist[node] ?: 9999

                if (nodeDistance < smallestDistance) {
                    smallestDistance = nodeDistance
                    currentNode = node
                }
            }
            if (smallestDistance >= 9999) {
                break
            }
            if (currentNode == toNode) { // toNode found
                break
            }

            // Check edges from currentNode
            val edgesFromCurrent = edges.filter { edge -> edge.fromNode == currentNode }

            // Update dist accordingly
            for (edge in edgesFromCurrent) {
                val neighbor = edge.toNode
                if (visitedNodes.contains(neighbor)) {
                    continue
                }

                val currentDist = dist[currentNode] ?: 9999
                val neighborDist = dist[neighbor] ?: 9999

                val newWeight = currentDist + edge.weight.toInt()
                if (newWeight < neighborDist) {
                    dist[neighbor] = newWeight
                    previousEdges[neighbor] = edge
                }
            }

            // Add currentNode to visitedNodes
            visitedNodes.add(currentNode)
            // Remove currentNode from unvisitedNodes
            unvisitedNodes.remove(currentNode)
        }

        // Backtrack to get final path
        val path = mutableListOf<Edge>()
        var backtrackNode = toNode

        while (backtrackNode != fromNode) {
            val edgeUsed = previousEdges[backtrackNode] ?: return null
            path.add(edgeUsed)
            backtrackNode = edgeUsed.fromNode
        }

        path.reverse()
        return path
    }

    fun getPathTime(edges: List<Edge?>, startIndex: Int = 0, timePerWeight: Int = 15): String {
        var time = 0

        val subEdges = edges.subList(startIndex, edges.count())
        subEdges.forEach { time += (it?.weight ?: 0) * timePerWeight }

        val minutes = time / 60
        val seconds = time % 60

        if (time > 0)
            return (
                (if (minutes > 0) "${minutes}m " else "") +
                (if (seconds > 0) "${seconds}s" else "")
            ).trim()
        else if (edges.count() > 0)
            return "fast"
        return ""
    }
}
