package com.example.campus360.data

import android.content.Context
import com.example.campus360.domain.history.HistoryItem
import org.json.JSONArray
import org.json.JSONObject
import java.io.FileNotFoundException

object History {
    private var history = mutableListOf<HistoryItem>()

    fun load(context: Context) {
        history = mutableListOf()

        try {
            val inputStream = context.openFileInput("history.json")
            val jsonText = inputStream.bufferedReader().readText()
            val jsonArray = JSONArray(jsonText)

            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val fromLocation = obj.getString("fromLocation")
                val toLocation = obj.getString("toLocation")
                val pathTime = obj.getString("pathTime")
                history.add(
                    HistoryItem(
                        fromLocation = fromLocation,
                        toLocation = toLocation,
                        pathTime = pathTime
                    )
                )
            }
        }
        catch(e: FileNotFoundException) {
            println("No previous history")
        }
    }

    fun setHistory(context: Context, newHistory: List<HistoryItem>) {
        history = newHistory.toMutableList()

        val jsonArray = JSONArray()
        for (item in history) {
            val obj = JSONObject()
            obj.put("fromLocation", item.fromLocation)
            obj.put("toLocation", item.toLocation)
            obj.put("pathTime", item.pathTime)
            jsonArray.put(obj)
        }

        context.openFileOutput("history.json", Context.MODE_PRIVATE).use { out ->
            out.write(jsonArray.toString().toByteArray())
        }
    }

    fun getHistory(): List<HistoryItem> {
        return history.toList()
    }
}