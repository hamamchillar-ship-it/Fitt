
package com.example.fitt.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.fitt.data.models.*

@Dao
interface WorkoutDao {
    
    @Query("SELECT * FROM workouts")
    fun getAllWorkouts(): Flow<List<Workout>>
    
    @Query("SELECT * FROM workouts WHERE type = :type")
    fun getWorkoutsByType(type: WorkoutType): Flow<List<Workout>>
    
    @Query("SELECT * FROM workouts WHERE id = :id")
    suspend fun getWorkoutById(id: String): Workout?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkout(workout: Workout)
    
    @Query("SELECT * FROM workout_sessions ORDER BY date DESC")
    fun getAllWorkoutSessions(): Flow<List<WorkoutSession>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkoutSession(session: WorkoutSession)
    
    @Query("SELECT * FROM workout_sessions WHERE date BETWEEN :startDate AND :endDate")
    fun getWorkoutSessionsInRange(startDate: Long, endDate: Long): Flow<List<WorkoutSession>>
}
