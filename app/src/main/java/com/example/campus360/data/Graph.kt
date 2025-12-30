package com.example.campus360.data

import android.content.Context
import androidx.compose.material3.NavigationDrawerItem
import com.example.campus360.R
import com.example.campus360.domain.graph.Edge
import com.example.campus360.domain.graph.NavDrawables
import com.example.campus360.domain.graph.Node
import com.example.campus360.domain.location.Location
import com.example.campus360.domain.location.LocationType
import org.json.JSONArray
import org.json.JSONObject

object Graph {
    private var nodes: MutableList<Node> = mutableListOf()
    private var edges: MutableList<Edge> = mutableListOf()

    fun load(context: Context) {
        val json = context.resources.openRawResource(R.raw.graph).bufferedReader().use { it.readText() }
        val jsonObject = JSONObject(json)

        val nodesArray = jsonObject.getJSONArray("nodes")
        for (i in 0 until nodesArray.length()) {
            val nodeObject = nodesArray[i] as JSONObject

            val nodeName = nodeObject.getString("name")

            val locationsJsonArray = nodeObject.getJSONArray("locations")
            val locationList = mutableListOf<String>()
            for (j in 0 until locationsJsonArray.length()) {
                locationList.add(j, locationsJsonArray.getString(j))
            }

            val floor = nodeObject.getInt("floor")

            nodes.add(i, Node(
                nodeName,
                locationList.toList(),
                floor
            ))
        }

        val edgesArray = jsonObject.getJSONArray("edges")
        for (i in 0 until edgesArray.length()) {
            val edgeObject = edgesArray[i] as JSONObject

            val fromNode = nodes.first { it.name == edgeObject.getString("from") }
            val toNode = nodes.first { it.name == edgeObject.getString("to") }
            val edgeWeight = edgeObject.getInt("weight")
            val edgeDrawable = NavDrawables.valueOf(edgeObject.getString("image"))
            val description = edgeObject.getString("description")

            edges.add(i, Edge(
                fromNode,
                toNode,
                edgeWeight,
                edgeDrawable,
                description
            ))
        }
    }

    fun getNodes(): List<Node> {
        return nodes.toList()
    }
    fun getEdges(): List<Edge> {
        return edges.toList()
    }
}