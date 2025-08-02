
package com.example.fitt.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.fitt.data.models.*

@Dao
interface SocialDao {
    
    @Query("SELECT * FROM challenges ORDER BY startDate DESC")
    fun getAllChallenges(): Flow<List<Challenge>>
    
    @Query("SELECT * FROM challenges WHERE isJoined = 1")
    fun getJoinedChallenges(): Flow<List<Challenge>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenge(challenge: Challenge)
    
    @Query("UPDATE challenges SET isJoined = :isJoined WHERE id = :id")
    suspend fun updateChallengeJoinStatus(id: String, isJoined: Boolean)
    
    @Query("SELECT * FROM leaderboard_entries ORDER BY rank ASC")
    fun getLeaderboard(): Flow<List<LeaderboardEntry>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeaderboardEntry(entry: LeaderboardEntry)
    
    @Query("SELECT * FROM workout_buddies WHERE isConnected = 1")
    fun getConnectedBuddies(): Flow<List<WorkoutBuddy>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkoutBuddy(buddy: WorkoutBuddy)
}
