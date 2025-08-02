
package com.example.fitt.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.fitt.data.models.*

@Dao
interface ProgressDao {
    
    @Query("SELECT * FROM weight_entries ORDER BY date DESC")
    fun getAllWeightEntries(): Flow<List<WeightEntry>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeightEntry(weightEntry: WeightEntry)
    
    @Query("SELECT * FROM body_measurements ORDER BY date DESC")
    fun getAllBodyMeasurements(): Flow<List<BodyMeasurement>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBodyMeasurement(measurement: BodyMeasurement)
    
    @Query("SELECT * FROM progress_photos ORDER BY date DESC")
    fun getAllProgressPhotos(): Flow<List<ProgressPhoto>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgressPhoto(photo: ProgressPhoto)
    
    @Query("SELECT * FROM achievements")
    fun getAllAchievements(): Flow<List<Achievement>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievement(achievement: Achievement)
    
    @Query("UPDATE achievements SET unlockedDate = :date WHERE id = :id")
    suspend fun unlockAchievement(id: String, date: Long)
}
