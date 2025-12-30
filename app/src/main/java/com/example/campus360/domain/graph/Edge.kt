package com.example.campus360.domain.graph

class Edge(
    val fromNode: Node,
    val toNode: Node,
    val weight: Number,
    val drawable: NavDrawables,
    val description: String
)
