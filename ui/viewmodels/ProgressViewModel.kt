
package com.example.fitt.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.example.fitt.data.database.FittDatabase
import com.example.fitt.data.models.*
import java.util.Date

class ProgressViewModel(private val database: FittDatabase) : ViewModel() {
    
    private val progressDao = database.progressDao()
    
    val weightEntries = progressDao.getAllWeightEntries()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val bodyMeasurements = progressDao.getAllBodyMeasurements()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val progressPhotos = progressDao.getAllProgressPhotos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val achievements = progressDao.getAllAchievements()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    private val _progressSummary = MutableStateFlow(ProgressSummary())
    val progressSummary = _progressSummary.asStateFlow()
    
    init {
        calculateProgressSummary()
    }
    
    fun addWeightEntry(weight: Float) {
        viewModelScope.launch {
            val entry = WeightEntry(
                id = java.util.UUID.randomUUID().toString(),
                weight = weight,
                date = Date()
            )
            progressDao.insertWeightEntry(entry)
        }
    }
    
    fun addBodyMeasurement(
        chest: Float? = null,
        waist: Float? = null,
        hips: Float? = null,
        arms: Float? = null,
        thighs: Float? = null
    ) {
        viewModelScope.launch {
            val measurement = BodyMeasurement(
                id = java.util.UUID.randomUUID().toString(),
                date = Date(),
                chest = chest,
                waist = waist,
                hips = hips,
                arms = arms,
                thighs = thighs
            )
            progressDao.insertBodyMeasurement(measurement)
        }
    }
    
    fun addProgressPhoto(filePath: String, type: PhotoType) {
        viewModelScope.launch {
            val photo = ProgressPhoto(
                id = java.util.UUID.randomUUID().toString(),
                filePath = filePath,
                date = Date(),
                type = type
            )
            progressDao.insertProgressPhoto(photo)
        }
    }
    
    fun unlockAchievement(achievementId: String) {
        viewModelScope.launch {
            progressDao.unlockAchievement(achievementId, Date().time)
        }
    }
    
    private fun calculateProgressSummary() {
        viewModelScope.launch {
            combine(
                weightEntries,
                bodyMeasurements,
                progressPhotos
            ) { weights, measurements, photos ->
                val weightChange = if (weights.size >= 2) {
                    weights.first().weight - weights.last().weight
                } else 0f
                
                ProgressSummary(
                    totalWeightEntries = weights.size,
                    weightChange = weightChange,
                    totalMeasurements = measurements.size,
                    totalPhotos = photos.size,
                    lastWeightEntry = weights.firstOrNull()
                )
            }.collect {
                _progressSummary.value = it
            }
        }
    }
}

data class ProgressSummary(
    val totalWeightEntries: Int = 0,
    val weightChange: Float = 0f,
    val totalMeasurements: Int = 0,
    val totalPhotos: Int = 0,
    val lastWeightEntry: WeightEntry? = null
)
