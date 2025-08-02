
package com.example.fitt.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "challenges")
data class Challenge(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val startDate: Date,
    val endDate: Date,
    val type: ChallengeType,
    val target: Int,
    val participants: Int = 0,
    val isJoined: Boolean = false
)

@Entity(tableName = "leaderboard_entries")
data class LeaderboardEntry(
    @PrimaryKey val id: String,
    val userId: String,
    val username: String,
    val score: Int,
    val rank: Int,
    val challengeId: String? = null
)

@Entity(tableName = "workout_buddies")
data class WorkoutBuddy(
    @PrimaryKey val id: String,
    val name: String,
    val email: String,
    val profileImageUrl: String? = null,
    val isConnected: Boolean = false
)

enum class ChallengeType {
    STEPS, WORKOUTS, CALORIES, DISTANCE, STREAK
}
