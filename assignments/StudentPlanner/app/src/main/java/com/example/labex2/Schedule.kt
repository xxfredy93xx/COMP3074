
package com.example.labex2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun Schedule() {

    val classes = listOf(
        Triple("Monday", "COMP 3074 - Lecture", "9:00 AM - 11:00 AM"),
        Triple("Monday", "COMP 3122 - Lecture", "11:00 AM - 1:00 PM"),
        Triple("Monday", "COMP 2136 - Lecture", "2:00 PM - 4:00 PM"),

        Triple("Wednesday", "COMP 3122 - Lab", "10:00 AM - 12:00 PM"),

        Triple("Thursday", "COMP 3123 - Lecture", "1:00 PM - 3:00 PM"),

        Triple("Friday", "COMP 3074 - Lab", "9:00 AM - 11:00 AM"),
        Triple("Friday", "COMP 3123 - Lab", "11:00 AM - 1:00 PM"),
        Triple("Friday", "COMP 2136 - Lab", "2:00 PM - 4:00 PM")
    )

    val days = listOf(
        "Monday", "Tuesday", "Wednesday",
        "Thursday", "Friday", "Saturday", "Sunday"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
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
                    text = "My Schedule",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                days.forEach { day ->

                    Text(
                        text = day,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    val dayClasses = classes.filter {
                        it.first == day
                    }

                    if (dayClasses.isEmpty()) {

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = "No classes scheduled",
                                modifier = Modifier.padding(12.dp),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                    } else {

                        dayClasses.forEach { classInfo ->

                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(15.dp),
                                border = BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.outline
                                ),
                                color = MaterialTheme.colorScheme.surfaceVariant
                            ) {

                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement =
                                        Arrangement.spacedBy(5.dp)
                                ) {

                                    Text(
                                        text = classInfo.second,
                                        style =
                                            MaterialTheme.typography.bodyLarge,
                                        fontWeight = FontWeight.Medium
                                    )

                                    Text(
                                        text = classInfo.third,
                                        style =
                                            MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }
                    }
                }

                HorizontalDivider()

                Text(
                    text = "Add Class +",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    label = { Text("Class Name") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    label = { Text("Time") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Button(
                    onClick = {},
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Class +")
                }
            }
        }
    }
}
