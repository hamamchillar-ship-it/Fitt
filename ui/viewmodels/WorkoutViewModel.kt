
package com.example.fitt.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.example.fitt.data.database.FittDatabase
import com.example.fitt.data.models.*
import com.example.fitt.services.ai.GeminiAIService

class WorkoutViewModel(
    private val database: FittDatabase,
    private val aiService: GeminiAIService
) : ViewModel() {
    
    private val workoutDao = database.workoutDao()
    
    val allWorkouts = workoutDao.getAllWorkouts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val workoutSessions = workoutDao.getAllWorkoutSessions()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    private val _currentWorkout = MutableStateFlow<Workout?>(null)
    val currentWorkout = _currentWorkout.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()
    
    fun getWorkoutsByType(type: WorkoutType): Flow<List<Workout>> {
        return workoutDao.getWorkoutsByType(type)
    }
    
    fun startWorkout(workoutId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val workout = workoutDao.getWorkoutById(workoutId)
            _currentWorkout.value = workout
            _isLoading.value = false
        }
    }
    
    fun completeWorkout(completedExercises: List<CompletedExercise>, duration: Int) {
        viewModelScope.launch {
            val currentWorkout = _currentWorkout.value ?: return@launch
            
            val session = WorkoutSession(
                id = java.util.UUID.randomUUID().toString(),
                workoutId = currentWorkout.id,
                date = java.util.Date(),
                completedExercises = completedExercises,
                totalDuration = duration,
                caloriesBurned = calculateCaloriesBurned(completedExercises, duration)
            )
            
            workoutDao.insertWorkoutSession(session)
            _currentWorkout.value = null
        }
    }
    
    fun generateAIWorkout(userProfile: UserProfile) {
        viewModelScope.launch {
            _isLoading.value = true
            aiService.generatePersonalizedWorkout(userProfile)
                .onSuccess { workout ->
                    workoutDao.insertWorkout(workout)
                }
                .onFailure { 
                    // Handle error
                }
            _isLoading.value = false
        }
    }
    
    private fun calculateCaloriesBurned(exercises: List<CompletedExercise>, duration: Int): Int {
        // Simple calculation - in real app, this would be more sophisticated
        return duration * 8 // 8 calories per minute average
    }
}
