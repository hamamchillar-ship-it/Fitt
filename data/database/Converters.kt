
package com.example.fitt.data.database

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.example.fitt.data.models.*
import java.util.Date

class Converters {
    
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }

    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toStringList(value: String): List<String> {
        return Gson().fromJson(value, object : TypeToken<List<String>>() {}.type)
    }

    @TypeConverter
    fun fromFitnessGoalList(value: List<FitnessGoal>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toFitnessGoalList(value: String): List<FitnessGoal> {
        return Gson().fromJson(value, object : TypeToken<List<FitnessGoal>>() {}.type)
    }

    @TypeConverter
    fun fromUserPreferences(value: UserPreferences): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toUserPreferences(value: String): UserPreferences {
        return Gson().fromJson(value, UserPreferences::class.java)
    }

    @TypeConverter
    fun fromExerciseList(value: List<Exercise>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toExerciseList(value: String): List<Exercise> {
        return Gson().fromJson(value, object : TypeToken<List<Exercise>>() {}.type)
    }

    @TypeConverter
    fun fromCompletedExerciseList(value: List<CompletedExercise>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toCompletedExerciseList(value: String): List<CompletedExercise> {
        return Gson().fromJson(value, object : TypeToken<List<CompletedExercise>>() {}.type)
    }

    @TypeConverter
    fun fromFoodList(value: List<Food>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toFoodList(value: String): List<Food> {
        return Gson().fromJson(value, object : TypeToken<List<Food>>() {}.type)
    }

    @TypeConverter
    fun fromPlannedMealList(value: List<PlannedMeal>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toPlannedMealList(value: String): List<PlannedMeal> {
        return Gson().fromJson(value, object : TypeToken<List<PlannedMeal>>() {}.type)
    }
}
