
package com.example.fitt.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "meals")
data class Meal(
    @PrimaryKey val id: String,
    val name: String,
    val date: Date,
    val mealType: MealType,
    val foods: List<Food>,
    val totalCalories: Int,
    val totalCarbs: Float,
    val totalProtein: Float,
    val totalFat: Float
)

@Entity(tableName = "foods")
data class Food(
    @PrimaryKey val id: String,
    val name: String,
    val brand: String? = null,
    val barcode: String? = null,
    val caloriesPerServing: Int,
    val carbsPerServing: Float,
    val proteinPerServing: Float,
    val fatPerServing: Float,
    val servingSize: String
)

@Entity(tableName = "meal_plans")
data class MealPlan(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val targetCalories: Int,
    val targetCarbs: Float,
    val targetProtein: Float,
    val targetFat: Float,
    val meals: List<PlannedMeal>
)

data class PlannedMeal(
    val mealType: MealType,
    val foods: List<PlannedFood>
)

data class PlannedFood(
    val foodId: String,
    val servings: Float
)

enum class MealType {
    BREAKFAST, LUNCH, DINNER, SNACK
}
