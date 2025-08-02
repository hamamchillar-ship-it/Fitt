
package com.example.fitt.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "weight_entries")
data class WeightEntry(
    @PrimaryKey val id: String,
    val weight: Float,
    val date: Date
)

@Entity(tableName = "body_measurements")
data class BodyMeasurement(
    @PrimaryKey val id: String,
    val date: Date,
    val chest: Float? = null,
    val waist: Float? = null,
    val hips: Float? = null,
    val arms: Float? = null,
    val thighs: Float? = null
)

@Entity(tableName = "progress_photos")
data class ProgressPhoto(
    @PrimaryKey val id: String,
    val filePath: String,
    val date: Date,
    val type: PhotoType
)

@Entity(tableName = "achievements")
data class Achievement(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val iconUrl: String,
    val unlockedDate: Date?,
    val category: AchievementCategory
)

enum class PhotoType {
    FRONT, SIDE, BACK
}

enum class AchievementCategory {
    WORKOUT, NUTRITION, CONSISTENCY, MILESTONE
}
