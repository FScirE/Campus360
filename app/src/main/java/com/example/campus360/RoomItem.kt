package com.example.campus360

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.materialIcon
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RoomItemCard(roomName: String, houseName: String, roomType: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(color = 0xffffffff),
        ),
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .border(2.dp, color = MaterialTheme.colorScheme.primary, shape = RoundedCornerShape(8.dp))
    ) {
        Box(modifier=Modifier.padding(12.dp)) {
            Row(

            ) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color(color = 0xffccccff)
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .width(48.dp)
                        .height(48.dp)
                ) { }
                Spacer(modifier = Modifier.width(12.dp))
                Column(

                ) {
                    if (roomType == "room") {
                        Text(text="Room $roomName")
                    }
                    else {
                        Text(text="$roomName")
                    }
                    Text(
                        text = "House $houseName",
                        fontSize = (12.sp)
                    )
                }
            }

        }
    }
}