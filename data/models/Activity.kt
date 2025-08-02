
package com.example.fitt.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "activities")
data class Activity(
    @PrimaryKey val id: String,
    val type: ActivityType,
    val date: Date,
    val duration: Int, // in minutes
    val distance: Float? = null, // in km
    val steps: Int? = null,
    val calories: Int,
    val averageHeartRate: Int? = null,
    val maxHeartRate: Int? = null,
    val pace: Float? = null // minutes per km
)

@Entity(tableName = "daily_stats")
data class DailyStats(
    @PrimaryKey val date: Date,
    val totalSteps: Int = 0,
    val totalDistance: Float = 0f,
    val totalCalories: Int = 0,
    val activeMinutes: Int = 0,
    val workoutsCompleted: Int = 0
)

enum class ActivityType {
    WALKING, RUNNING, CYCLING, SWIMMING, HIKING, OTHER
}
