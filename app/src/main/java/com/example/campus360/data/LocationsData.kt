package com.example.campus360.data

import android.content.Context
import com.example.campus360.domain.location.Location
import com.example.campus360.R
import com.example.campus360.domain.location.LocationType
import org.json.JSONArray
import org.json.JSONObject

object LocationsData {
    private var locations: MutableList<Location> = mutableListOf()

    fun load(context: Context) {
        val json = context.resources.openRawResource(R.raw.locations).bufferedReader().use { it.readText() }
        val jsonArray = JSONArray(json)
        for (i in 0 until jsonArray.length()) {
            val jsonObject = jsonArray[i] as JSONObject
            locations.add(i, Location(
                jsonObject.getString("name"),
                LocationType.valueOf(jsonObject.getString("type")),
                jsonObject.getString("house")[0],
                jsonObject.getInt("floor")
            ))
        }
    }

    fun getLocations(): List<Location> {
        return locations.toList()
    }
}