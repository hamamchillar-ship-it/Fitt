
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
fun ProgressScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Overview", "Weight", "Measurements", "Photos")
    
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        CenterAlignedTopAppBar(
            title = { Text("Progress") },
            actions = {
                IconButton(onClick = { /* Add new entry */ }) {
                    Icon(Icons.Default.Add, contentDescription = "Add Entry")
                }
            }
        )
        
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
        
        when (selectedTab) {
            0 -> OverviewTab()
            1 -> WeightTab()
            2 -> MeasurementsTab()
            3 -> PhotosTab()
        }
    }
}

@Composable
fun OverviewTab() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Progress Summary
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
                        text = "Your Progress",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        ProgressStat(
                            icon = Icons.Default.TrendingDown,
                            value = "-5.2 kg",
                            label = "Weight Lost",
                            color = MaterialTheme.colorScheme.primary
                        )
                        ProgressStat(
                            icon = Icons.Default.EmojiEvents,
                            value = "15",
                            label = "Achievements",
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        ProgressStat(
                            icon = Icons.Default.CalendarToday,
                            value = "42",
                            label = "Days Active",
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }
        }
        
        item {
            // Current Goals
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Current Goals",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    goalsList.forEach { goal ->
                        GoalProgressItem(goal = goal)
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
        
        item {
            // Recent Achievements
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
                            text = "Recent Achievements",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        TextButton(onClick = { /* View all */ }) {
                            Text("View All")
                        }
                    }
                    
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(achievements) { achievement ->
                            AchievementCard(achievement = achievement)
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
                    Text(
                        text = "This Week",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        WeeklyProgressStat("Workouts", "5/7")
                        WeeklyProgressStat("Weight", "-0.3 kg")
                        WeeklyProgressStat("Calories", "12,500")
                        WeeklyProgressStat("Sleep", "7.5h avg")
                    }
                }
            }
        }
    }
}

@Composable
fun WeightTab() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Weight Chart Placeholder
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Weight Trend",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Chart would go here
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Weight Chart\n(Chart component would be implemented here)",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        
        item {
            Text(
                text = "Weight Entries",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        items(weightEntries) { entry ->
            WeightEntryCard(entry = entry)
        }
    }
}

@Composable
fun MeasurementsTab() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Latest Measurements
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Latest Measurements",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    measurementTypes.forEach { measurement ->
                        MeasurementRow(measurement = measurement)
                        if (measurement != measurementTypes.last()) {
                            Divider(modifier = Modifier.padding(vertical = 8.dp))
                        }
                    }
                }
            }
        }
        
        item {
            Text(
                text = "Measurement History",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        items(measurementHistory) { entry ->
            MeasurementHistoryCard(entry = entry)
        }
    }
}

@Composable
fun PhotosTab() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Add Photo Section
            Card(
                onClick = { /* Add photo */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Take Progress Photo",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Track your visual progress",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        
        item {
            Text(
                text = "Progress Photos",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        
        items(progressPhotos.chunked(2)) { photoRow ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                photoRow.forEach { photo ->
                    PhotoCard(
                        photo = photo,
                        modifier = Modifier.weight(1f)
                    )
                }
                // Fill remaining space if odd number of photos
                if (photoRow.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

// Additional composable functions for the progress screen components...

@Composable
fun ProgressStat(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    label: String,
    color: androidx.compose.ui.graphics.Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(32.dp)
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
    }
}

@Composable
fun GoalProgressItem(goal: GoalItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = goal.name,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "${goal.current}/${goal.target} ${goal.unit}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "${(goal.progress * 100).toInt()}%",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold
            )
            LinearProgressIndicator(
                progress = goal.progress,
                modifier = Modifier.width(80.dp)
            )
        }
    }
}

@Composable
fun AchievementCard(achievement: AchievementItem) {
    Card(
        modifier = Modifier.width(120.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = achievement.emoji,
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = achievement.name,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = achievement.date,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun WeeklyProgressStat(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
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
fun WeightEntryCard(entry: WeightEntryItem) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.MonitorWeight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(12.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${entry.weight} kg",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = entry.date,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            if (entry.change != null) {
                Text(
                    text = if (entry.change > 0) "+${entry.change} kg" else "${entry.change} kg",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (entry.change < 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun MeasurementRow(measurement: MeasurementType) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = measurement.name,
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            text = "${measurement.current} cm",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun MeasurementHistoryCard(entry: MeasurementHistoryItem) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = entry.date,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            
            entry.measurements.forEach { measurement ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = measurement.name,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = "${measurement.value} cm",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
fun PhotoCard(
    photo: ProgressPhotoItem,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
    ) {
        Column {
            // Photo placeholder
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Image,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Column(
                modifier = Modifier.padding(12.dp)
            ) {
                Text(
                    text = photo.type,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = photo.date,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// Data classes for progress screen
data class GoalItem(
    val name: String,
    val current: Int,
    val target: Int,
    val unit: String,
    val progress: Float
)

data class AchievementItem(
    val name: String,
    val emoji: String,
    val date: String
)

data class WeightEntryItem(
    val weight: Float,
    val date: String,
    val change: Float?
)

data class MeasurementType(
    val name: String,
    val current: Float
)

data class MeasurementHistoryItem(
    val date: String,
    val measurements: List<MeasurementData>
)

data class MeasurementData(
    val name: String,
    val value: Float
)

data class ProgressPhotoItem(
    val type: String,
    val date: String,
    val filePath: String
)

// Sample data
val goalsList = listOf(
    GoalItem("Lose Weight", 3, 5, "kg", 0.6f),
    GoalItem("Daily Steps", 8432, 10000, "steps", 0.84f),
    GoalItem("Workout Days", 4, 5, "days", 0.8f),
    GoalItem("Water Intake", 6, 8, "glasses", 0.75f)
)

val achievements = listOf(
    AchievementItem("First Workout", "🏋️", "2 days ago"),
    AchievementItem("Week Streak", "🔥", "1 week ago"),
    AchievementItem("5K Steps", "👟", "3 days ago"),
    AchievementItem("Meal Logger", "🍎", "5 days ago")
)

val weightEntries = listOf(
    WeightEntryItem(68.5f, "Today", -0.2f),
    WeightEntryItem(68.7f, "Yesterday", -0.1f),
    WeightEntryItem(68.8f, "2 days ago", -0.3f),
    WeightEntryItem(69.1f, "3 days ago", 0.1f),
    WeightEntryItem(69.0f, "4 days ago", -0.5f)
)

val measurementTypes = listOf(
    MeasurementType("Chest", 95.0f),
    MeasurementType("Waist", 82.0f),
    MeasurementType("Hips", 96.0f),
    MeasurementType("Arms", 32.0f),
    MeasurementType("Thighs", 58.0f)
)

val measurementHistory = listOf(
    MeasurementHistoryItem(
        "Today",
        listOf(
            MeasurementData("Chest", 95.0f),
            MeasurementData("Waist", 82.0f),
            MeasurementData("Hips", 96.0f)
        )
    ),
    MeasurementHistoryItem(
        "1 week ago",
        listOf(
            MeasurementData("Chest", 95.5f),
            MeasurementData("Waist", 83.0f),
            MeasurementData("Hips", 97.0f)
        )
    )
)

val progressPhotos = listOf(
    ProgressPhotoItem("Front View", "Today", ""),
    ProgressPhotoItem("Side View", "Today", ""),
    ProgressPhotoItem("Front View", "1 week ago", ""),
    ProgressPhotoItem("Side View", "1 week ago", "")
)
