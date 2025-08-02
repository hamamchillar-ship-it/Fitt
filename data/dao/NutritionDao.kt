
package com.example.fitt.data.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.example.fitt.data.models.*

@Dao
interface NutritionDao {
    
    @Query("SELECT * FROM meals WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getMealsInRange(startDate: Long, endDate: Long): Flow<List<Meal>>
    
    @Query("SELECT * FROM foods WHERE name LIKE :query OR brand LIKE :query")
    suspend fun searchFoods(query: String): List<Food>
    
    @Query("SELECT * FROM foods WHERE barcode = :barcode")
    suspend fun getFoodByBarcode(barcode: String): Food?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeal(meal: Meal)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFood(food: Food)
    
    @Query("SELECT * FROM meal_plans")
    fun getAllMealPlans(): Flow<List<MealPlan>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMealPlan(mealPlan: MealPlan)
}
