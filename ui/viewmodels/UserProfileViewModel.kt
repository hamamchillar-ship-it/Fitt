
package com.example.fitt.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.example.fitt.data.database.FittDatabase
import com.example.fitt.data.models.UserProfile

class UserProfileViewModel(private val database: FittDatabase) : ViewModel() {
    
    private val userProfileDao = database.userProfileDao()
    
    val userProfile = userProfileDao.getUserProfile()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
    
    fun updateUserProfile(userProfile: UserProfile) {
        viewModelScope.launch {
            userProfileDao.insertUserProfile(userProfile)
        }
    }
    
    fun createInitialProfile(
        name: String,
        age: Int,
        weight: Float,
        height: Float
    ) {
        val profile = UserProfile(
            name = name,
            age = age,
            weight = weight,
            height = height
        )
        updateUserProfile(profile)
    }
}
