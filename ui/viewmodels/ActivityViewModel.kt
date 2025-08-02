
package com.example.fitt.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.example.fitt.data.database.FittDatabase
import com.example.fitt.data.models.*
import java.util.Date

class ActivityViewModel(private val database: FittDatabase) : ViewModel() {
    
    private val activityDao = database.activityDao()
    
    val allActivities = activityDao.getAllActivities()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val dailyStats = activityDao.getAllDailyStats()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    private val _todaysStats = MutableStateFlow(DailyStats(Date()))
    val todaysStats = _todaysStats.asStateFlow()
    
    private val _isTracking = MutableStateFlow(false)
    val isTracking = _isTracking.asStateFlow()
    
    init {
        loadTodaysStats()
    }
    
    fun startActivity(type: ActivityType) {
        _isTracking.value = true
    }
    
    fun stopActivity(
        type: ActivityType,
        duration: Int,
        distance: Float? = null,
        steps: Int? = null,
        calories: Int
    ) {
        viewModelScope.launch {
            val activity = Activity(
                id = java.util.UUID.randomUUID().toString(),
                type = type,
                date = Date(),
                duration = duration,
                distance = distance,
                steps = steps,
                calories = calories
            )
            
            activityDao.insertActivity(activity)
            updateTodaysStats(activity)
            _isTracking.value = false
        }
    }
    
    fun addSteps(steps: Int) {
        viewModelScope.launch {
            val currentStats = _todaysStats.value
            val updatedStats = currentStats.copy(
                totalSteps = currentStats.totalSteps + steps
            )
            _todaysStats.value = updatedStats
            activityDao.updateDailyStats(updatedStats)
        }
    }
    
    fun getActivitiesInRange(startDate: Date, endDate: Date): Flow<List<Activity>> {
        return activityDao.getActivitiesInRange(startDate.time, endDate.time)
    }
    
    private fun loadTodaysStats() {
        viewModelScope.launch {
            val today = Date()
            val stats = activityDao.getDailyStatsForDate(today.time)
            _todaysStats.value = stats ?: DailyStats(today)
        }
    }
    
    private suspend fun updateTodaysStats(activity: Activity) {
        val currentStats = _todaysStats.value
        val updatedStats = currentStats.copy(
            totalDistance = currentStats.totalDistance + (activity.distance ?: 0f),
            totalCalories = currentStats.totalCalories + activity.calories,
            activeMinutes = currentStats.activeMinutes + activity.duration,
            totalSteps = currentStats.totalSteps + (activity.steps ?: 0)
        )
        _todaysStats.value = updatedStats
        activityDao.updateDailyStats(updatedStats)
    }
}
