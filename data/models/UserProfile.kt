
package com.example.fitt.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profiles")
data class UserProfile(
    @PrimaryKey val id: String = "main_user",
    val name: String = "",
    val age: Int = 0,
    val weight: Float = 0f,
    val height: Float = 0f,
    val fitnessLevel: FitnessLevel = FitnessLevel.BEGINNER,
    val goals: List<FitnessGoal> = emptyList(),
    val healthConditions: List<String> = emptyList(),
    val preferences: UserPreferences = UserPreferences()
)

enum class FitnessLevel {
    BEGINNER, INTERMEDIATE, ADVANCED
}

enum class FitnessGoal {
    WEIGHT_LOSS, MUSCLE_GAIN, ENDURANCE, FLEXIBILITY, GENERAL_FITNESS
}

data class UserPreferences(
    val preferredWorkoutTime: String = "",
    val workoutDuration: Int = 30,
    val reminderEnabled: Boolean = true,
    val darkMode: Boolean = false
)
