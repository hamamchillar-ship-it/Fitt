
package com.example.fitt.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.example.fitt.data.models.*

@Database(
    entities = [
        UserProfile::class,
        Workout::class,
        WorkoutSession::class,
        Meal::class,
        Food::class,
        MealPlan::class,
        Activity::class,
        DailyStats::class,
        WeightEntry::class,
        BodyMeasurement::class,
        ProgressPhoto::class,
        Achievement::class,
        Challenge::class,
        LeaderboardEntry::class,
        WorkoutBuddy::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FittDatabase : RoomDatabase() {
    
    abstract fun userProfileDao(): UserProfileDao
    abstract fun workoutDao(): WorkoutDao
    abstract fun nutritionDao(): NutritionDao
    abstract fun activityDao(): ActivityDao
    abstract fun progressDao(): ProgressDao
    abstract fun socialDao(): SocialDao
    
    companion object {
        @Volatile
        private var INSTANCE: FittDatabase? = null
        
        fun getDatabase(context: Context): FittDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FittDatabase::class.java,
                    "fitt_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
