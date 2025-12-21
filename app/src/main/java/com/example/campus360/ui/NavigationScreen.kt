package com.example.campus360.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun NavigationScreen() {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CurrentStep()
        Spacer(modifier = Modifier.height(height = 24.dp))
        VisualNavigationCard()
        Spacer(modifier = Modifier.height(height = 40.dp))
        CurrentStepIndicator()
    }
}

@Composable
fun CurrentStep() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.14f)
            .background(MaterialTheme.colorScheme.primary)
            .padding(start = 24.dp)
    ) {
        Text(text = "Step 1 of 3", fontSize = 20.sp)
        Spacer(Modifier.height(height = 4.dp))
        Text(text = "Room J1630 --> Multisalen")
    }
}

@Composable
fun VisualNavigationCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .fillMaxHeight(0.8f)
            .border(1.dp, color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(8.dp))
    ) {

    }
}

@Composable
fun CurrentStepIndicator() {

}