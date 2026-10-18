
package com.example.labex2

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun Homework() {

    val homework = listOf(
        Triple("Today - Oct 11", "COMP 3074 - Lab Exercise 2", "11:59 PM"),
        Triple("Today - Oct 11", "COMP 3122 - Pandas Homework", "11:59 PM"),

        Triple("Tomorrow - Oct 12", "COMP 3123 - Express.js Assignment", "11:59 PM"),

        Triple("Tuesday - Oct 13", "COMP 2136 - Chapter Review", "5:00 PM"),

        Triple("Wednesday - Oct 14", "COMP 3122 - Data Analysis Project", "11:59 PM"),

        Triple("Thursday - Oct 15", "COMP 3074 - Android UI Assignment", "11:59 PM"),

        Triple("Friday - Oct 16", "COMP 3123 - REST API Lab", "11:59 PM"),

        Triple("Saturday - Oct 17", "COMP 2136 - Research Homework", "11:59 PM"),

        Triple("Sunday - Oct 18", "COMP 3074 - Project Proposal", "11:59 PM")
    )

    val dueDates = homework.map { it.first }.distinct()

    var selectedClass by remember { mutableStateOf("COMP 3074") }
    var classMenuExpanded by remember { mutableStateOf(false) }
    var isAssignment by remember { mutableStateOf(false) }
    var dueDate by remember { mutableStateOf("") }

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
                    text = "My Homework",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                dueDates.forEach { date ->

                    val isUrgent =
                        date.startsWith("Today") ||
                                date.startsWith("Tomorrow")

                    Text(
                        text = date,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    homework
                        .filter { it.first == date }
                        .forEach { item ->

                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(15.dp),
                                border = BorderStroke(
                                    1.dp,
                                    if (isUrgent) Color(0xFFE5A0A0)
                                    else MaterialTheme.colorScheme.outline
                                ),
                                color = if (isUrgent) Color(0xFFFFDADA)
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
                                            text = item.second,
                                            style = MaterialTheme.typography.bodyLarge,
                                            fontWeight = FontWeight.Medium,
                                            color = if (isUrgent) Color(0xFF842121)
                                            else MaterialTheme.colorScheme.onSurface
                                        )

                                        Text(
                                            text = "Due: ${item.third}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = if (isUrgent) Color(0xFF842121)
                                            else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }

                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .background(
                                                Color(0xFF2E9D55),
                                                CircleShape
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
                }

                HorizontalDivider()

                Text(
                    text = "Add Homework",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Class",
                    style = MaterialTheme.typography.bodyMedium
                )

                Box {
                    OutlinedButton(
                        onClick = { classMenuExpanded = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(selectedClass)
                        Spacer(modifier = Modifier.weight(1f))
                        Text("▼")
                    }

                    DropdownMenu(
                        expanded = classMenuExpanded,
                        onDismissRequest = { classMenuExpanded = false }
                    ) {
                        listOf(
                            "COMP 3074",
                            "COMP 3122",
                            "COMP 3123",
                            "COMP 2136"
                        ).forEach { className ->
                            DropdownMenuItem(
                                text = { Text(className) },
                                onClick = {
                                    selectedClass = className
                                    classMenuExpanded = false
                                }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text(
                        text = "Assignment?",
                        modifier = Modifier.weight(1f)
                    )

                    Checkbox(
                        checked = isAssignment,
                        onCheckedChange = {
                            isAssignment = it
                        }
                    )
                }

                OutlinedTextField(
                    value = dueDate,
                    onValueChange = { dueDate = it },
                    label = { Text("Due Date") },
                    placeholder = { Text("YYYY-MM-DD") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Homework +")
                }
            }
        }
    }
}
