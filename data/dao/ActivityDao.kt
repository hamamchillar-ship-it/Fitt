
package com.example.fitt.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.fitt.data.models.*

@Dao
interface ActivityDao {
    
    @Query("SELECT * FROM activities ORDER BY date DESC")
    fun getAllActivities(): Flow<List<Activity>>
    
    @Query("SELECT * FROM activities WHERE date BETWEEN :startDate AND :endDate")
    fun getActivitiesInRange(startDate: Long, endDate: Long): Flow<List<Activity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivity(activity: Activity)
    
    @Query("SELECT * FROM daily_stats ORDER BY date DESC")
    fun getAllDailyStats(): Flow<List<DailyStats>>
    
    @Query("SELECT * FROM daily_stats WHERE date = :date")
    suspend fun getDailyStatsForDate(date: Long): DailyStats?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDailyStats(dailyStats: DailyStats)
    
    @Update
    suspend fun updateDailyStats(dailyStats: DailyStats)
}
