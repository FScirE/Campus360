package com.example.campus360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.campus360.data.Graph
import com.example.campus360.data.History
import com.example.campus360.data.LocationsData
import com.example.campus360.data.QRUrlsData
import com.example.campus360.ui.screens.MainScreen
import com.example.campus360.ui.theme.Campus360Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        LocationsData.load(this)
        QRUrlsData.load(this)
        Graph.load(this)
        History.load(this)

        enableEdgeToEdge()
        setContent {
            Campus360Theme(dynamicColor = false ) {
                MainScreen()
            }
        }
    }
}