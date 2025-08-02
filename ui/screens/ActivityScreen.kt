
package com.example.fitt.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityScreen(navController: NavController) {
    var isTracking by remember { mutableStateOf(false) }
    var selectedActivity by remember { mutableStateOf("Walking") }
    
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        CenterAlignedTopAppBar(
            title = { Text("Activity") },
            actions = {
                IconButton(onClick = { /* Open settings */ }) {
                    Icon(Icons.Default.Settings, contentDescription = "Settings")
                }
            }
        )
        
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                // Today's Summary
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Today's Activity",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            ActivityStat(
                                icon = Icons.Default.DirectionsWalk,
                                value = "8,432",
                                label = "Steps",
                                progress = 0.84f
                            )
                            ActivityStat(
                                icon = Icons.Default.LocalFireDepartment,
                                value = "1,850",
                                label = "Calories",
                                progress = 0.92f
                            )
                            ActivityStat(
                                icon = Icons.Default.Timer,
                                value = "45",
                                label = "Active Min",
                                progress = 0.75f
                            )
                            ActivityStat(
                                icon = Icons.Default.Straighten,
                                value = "6.2",
                                label = "Distance (km)",
                                progress = 0.62f
                            )
                        }
                    }
                }
            }
            
            item {
                // Activity Tracking
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "Track Activity",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        // Activity Type Selection
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(activityTypes) { activity ->
                                FilterChip(
                                    onClick = { selectedActivity = activity.name },
                                    label = { Text(activity.name) },
                                    selected = selectedActivity == activity.name,
                                    leadingIcon = {
                                        Icon(
                                            imageVector = activity.icon,
                                            contentDescription = null
                                        )
                                    }
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Start/Stop Button
                        Button(
                            onClick = { isTracking = !isTracking },
                            modifier = Modifier.fillMaxWidth(),
                            colors = if (isTracking) {
                                ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.error
                                )
                            } else {
                                ButtonDefaults.buttonColors()
                            }
                        ) {
                            Icon(
                                imageVector = if (isTracking) Icons.Default.Stop else Icons.Default.PlayArrow,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(if (isTracking) "Stop $selectedActivity" else "Start $selectedActivity")
                        }
                        
                        if (isTracking) {
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            // Live Tracking Stats
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                )
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Text(
                                        text = "Live Tracking",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        LiveStat("Duration", "15:30")
                                        LiveStat("Distance", "2.1 km")
                                        LiveStat("Pace", "7:24/km")
                                        LiveStat("Calories", "180")
                                    }
                                }
                            }
                        }
                    }
                }
            }
            
            item {
                // Weekly Summary
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "This Week",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            TextButton(onClick = { /* View details */ }) {
                                Text("View Details")
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            WeeklyStat("Workouts", "5")
                            WeeklyStat("Total Time", "4h 20m")
                            WeeklyStat("Avg HR", "145 bpm")
                            WeeklyStat("Calories", "2,850")
                        }
                    }
                }
            }
            
            item {
                Text(
                    text = "Recent Activities",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            
            items(recentActivityList) { activity ->
                ActivityCard(activity = activity)
            }
        }
    }
}

@Composable
fun ActivityStat(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    progress: Float
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = progress,
            modifier = Modifier.width(60.dp)
        )
    }
}

@Composable
fun LiveStat(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun WeeklyStat(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun ActivityCard(
    activity: ActivityHistoryItem
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = activity.icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = activity.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${activity.duration} • ${activity.distance}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = activity.date,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "${activity.calories} cal",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )
                if (activity.heartRate != null) {
                    Text(
                        text = "❤️ ${activity.heartRate} bpm",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

data class ActivityType(
    val name: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

data class ActivityHistoryItem(
    val name: String,
    val duration: String,
    val distance: String,
    val calories: Int,
    val date: String,
    val heartRate: Int?,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

val activityTypes = listOf(
    ActivityType("Walking", Icons.Default.DirectionsWalk),
    ActivityType("Running", Icons.Default.DirectionsRun),
    ActivityType("Cycling", Icons.Default.DirectionsBike),
    ActivityType("Swimming", Icons.Default.Pool),
    ActivityType("Hiking", Icons.Default.Hiking)
)

val recentActivityList = listOf(
    ActivityHistoryItem(
        "Morning Run", "35:20", "5.2 km", 320, "Today 7:30 AM", 145,
        Icons.Default.DirectionsRun
    ),
    ActivityHistoryItem(
        "Evening Walk", "25:15", "2.8 km", 180, "Yesterday 6:45 PM", 110,
        Icons.Default.DirectionsWalk
    ),
    ActivityHistoryItem(
        "Bike Ride", "45:30", "12.5 km", 280, "2 days ago", 135,
        Icons.Default.DirectionsBike
    ),
    ActivityHistoryItem(
        "Swimming", "30:00", "1.2 km", 250, "3 days ago", null,
        Icons.Default.Pool
    )
)
