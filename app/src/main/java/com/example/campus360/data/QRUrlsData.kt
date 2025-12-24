package com.example.campus360.data

import android.content.Context
import com.example.campus360.R
import com.example.campus360.domain.Location
import com.example.campus360.domain.LocationType
import org.json.JSONArray
import org.json.JSONObject

object QRUrlsData {
    private var QRUrls: MutableMap<String, String> = mutableMapOf()

    fun load(context: Context) {
        val json = context.resources.openRawResource(R.raw.roomurls).bufferedReader().use { it.readText() }
        val jsonObject = JSONObject(json)
        for (key in jsonObject.keys()) {
            QRUrls[key] = jsonObject.getString(key)
        }
    }

    fun getQRUrls(): Map<String, String> {
        return QRUrls.toMap()
    }
}