
package com.example.fitt.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.fitt.data.models.UserProfile

@Dao
interface UserProfileDao {
    
    @Query("SELECT * FROM user_profiles WHERE id = 'main_user'")
    fun getUserProfile(): Flow<UserProfile?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserProfile(userProfile: UserProfile)
    
    @Update
    suspend fun updateUserProfile(userProfile: UserProfile)
    
    @Delete
    suspend fun deleteUserProfile(userProfile: UserProfile)
}
