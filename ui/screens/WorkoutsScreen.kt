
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
fun WorkoutsScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("All", "Strength", "Cardio", "Yoga", "HIIT")
    
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Top Bar
        CenterAlignedTopAppBar(
            title = { Text("Workouts") },
            actions = {
                IconButton(onClick = { navController.navigate("ai_coach") }) {
                    Icon(Icons.Default.Psychology, contentDescription = "AI Coach")
                }
            }
        )
        
        // Filter Tabs
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            modifier = Modifier.fillMaxWidth()
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    text = { Text(title) },
                    selected = selectedTab == index,
                    onClick = { selectedTab = index }
                )
            }
        }
        
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                // Quick Start Section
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
                            text = "Quick Start",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(quickWorkouts) { workout ->
                                Card(
                                    onClick = { navController.navigate("workout_detail/${workout.id}") },
                                    modifier = Modifier.width(150.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Icon(
                                            imageVector = workout.icon,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = workout.name,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium
                                        )
                                        Text(
                                            text = "${workout.duration} min",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Recommended for You",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    TextButton(onClick = { }) {
                        Text("See All")
                    }
                }
            }
            
            items(sampleWorkouts) { workout ->
                WorkoutCard(
                    workout = workout,
                    onClick = { navController.navigate("workout_detail/${workout.id}") }
                )
            }
        }
    }
}

@Composable
fun WorkoutCard(
    workout: WorkoutItem,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.size(60.dp)
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = workout.icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = workout.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "${workout.duration} min • ${workout.difficulty}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${workout.exercises} exercises",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Start workout",
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${workout.calories} cal",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

data class WorkoutItem(
    val id: String,
    val name: String,
    val duration: Int,
    val difficulty: String,
    val exercises: Int,
    val calories: Int,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

val quickWorkouts = listOf(
    WorkoutItem("1", "Morning Stretch", 10, "Easy", 5, 50, Icons.Default.SelfImprovement),
    WorkoutItem("2", "Quick HIIT", 15, "Hard", 6, 200, Icons.Default.Timer),
    WorkoutItem("3", "Core Blast", 20, "Medium", 8, 150, Icons.Default.FitnessCenter)
)

val sampleWorkouts = listOf(
    WorkoutItem("4", "Upper Body Strength", 45, "Intermediate", 12, 300, Icons.Default.FitnessCenter),
    WorkoutItem("5", "Cardio Burn", 35, "Intermediate", 8, 350, Icons.Default.DirectionsRun),
    WorkoutItem("6", "Yoga Flow", 60, "Beginner", 15, 200, Icons.Default.SelfImprovement),
    WorkoutItem("7", "HIIT Blast", 25, "Advanced", 10, 400, Icons.Default.Timer),
    WorkoutItem("8", "Lower Body Power", 50, "Intermediate", 14, 320, Icons.Default.FitnessCenter)
)
