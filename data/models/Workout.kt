
package com.example.fitt.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "workouts")
data class Workout(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val type: WorkoutType,
    val duration: Int, // in minutes
    val difficulty: DifficultyLevel,
    val exercises: List<Exercise>,
    val videoUrl: String? = null,
    val instructions: String = ""
)

@Entity(tableName = "workout_sessions")
data class WorkoutSession(
    @PrimaryKey val id: String,
    val workoutId: String,
    val date: Date,
    val completedExercises: List<CompletedExercise>,
    val totalDuration: Int,
    val caloriesBurned: Int
)

data class Exercise(
    val id: String,
    val name: String,
    val sets: Int,
    val reps: Int,
    val weight: Float? = null,
    val duration: Int? = null, // for time-based exercises
    val instructions: String = "",
    val videoUrl: String? = null
)

data class CompletedExercise(
    val exerciseId: String,
    val actualSets: Int,
    val actualReps: Int,
    val actualWeight: Float? = null,
    val actualDuration: Int? = null
)

enum class WorkoutType {
    STRENGTH, CARDIO, YOGA, FLEXIBILITY, HIIT, PILATES
}

enum class DifficultyLevel {
    EASY, MEDIUM, HARD
}
