
package com.example.fitt.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.example.fitt.data.database.FittDatabase
import com.example.fitt.data.models.*

class SocialViewModel(private val database: FittDatabase) : ViewModel() {
    
    private val socialDao = database.socialDao()
    
    val allChallenges = socialDao.getAllChallenges()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val joinedChallenges = socialDao.getJoinedChallenges()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val leaderboard = socialDao.getLeaderboard()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val workoutBuddies = socialDao.getConnectedBuddies()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    private val _userRank = MutableStateFlow(0)
    val userRank = _userRank.asStateFlow()
    
    fun joinChallenge(challengeId: String) {
        viewModelScope.launch {
            socialDao.updateChallengeJoinStatus(challengeId, true)
        }
    }
    
    fun leaveChallenge(challengeId: String) {
        viewModelScope.launch {
            socialDao.updateChallengeJoinStatus(challengeId, false)
        }
    }
    
    fun addWorkoutBuddy(buddy: WorkoutBuddy) {
        viewModelScope.launch {
            socialDao.insertWorkoutBuddy(buddy)
        }
    }
    
    fun updateLeaderboardScore(userId: String, score: Int) {
        viewModelScope.launch {
            // Calculate new rank based on score
            val currentLeaderboard = leaderboard.value
            val newRank = currentLeaderboard.count { it.score > score } + 1
            
            val entry = LeaderboardEntry(
                id = java.util.UUID.randomUUID().toString(),
                userId = userId,
                username = "Current User", // This would come from user profile
                score = score,
                rank = newRank
            )
            
            socialDao.insertLeaderboardEntry(entry)
            _userRank.value = newRank
        }
    }
    
    fun createChallenge(
        name: String,
        description: String,
        type: ChallengeType,
        target: Int,
        duration: Int // days
    ) {
        viewModelScope.launch {
            val startDate = java.util.Date()
            val endDate = java.util.Date(startDate.time + duration * 24 * 60 * 60 * 1000)
            
            val challenge = Challenge(
                id = java.util.UUID.randomUUID().toString(),
                name = name,
                description = description,
                startDate = startDate,
                endDate = endDate,
                type = type,
                target = target
            )
            
            socialDao.insertChallenge(challenge)
        }
    }
}
