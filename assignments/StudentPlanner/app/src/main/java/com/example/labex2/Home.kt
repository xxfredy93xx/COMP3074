
package com.example.labex2
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun Home() {


    val notifications = listOf(
        "COMP 3074 starting soon!" to "10:00 AM",
        "Homework due Today!" to "10:30 AM",
        "Project due Tomorrow!" to "11:00 AM",
        "COMP 3074 Lab Today!" to "11:30 AM",
        "COMP 3123 class starting soon!" to "12:00 PM",
        "Assignment due Today!" to "1:00 PM",
        "COMP 3122 lecture Tomorrow!" to "2:00 PM",
        "Group project meeting Today!" to "3:00 PM",
        "Study session reminder!" to "4:00 PM",
        "Quiz scheduled for Tomorrow!" to "5:00 PM"
    )


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(30.dp),
            border = BorderStroke(
                2.dp,
                MaterialTheme.colorScheme.outline
            ),
            color = MaterialTheme.colorScheme.surface
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Upcoming Events",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                notifications.forEach { (message, time) ->
                    HomeNotification(message, time)
                }
            }
        }
    }
}


@Composable
fun HomeNotification(message: String, time: String) {

    val isToday = message.contains("today", ignoreCase = true)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        border = BorderStroke(
            1.dp,
            if (isToday) Color(0xFFE5A0A0)
            else MaterialTheme.colorScheme.outline
        ),
        color = if (isToday) Color(0xFFFFDADA)
        else MaterialTheme.colorScheme.surfaceVariant
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {

                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (isToday) Color(0xFF842121)
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = time,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isToday) Color(0xFF842121)
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        color = Color(0xFF2E9D55),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "✓",
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
