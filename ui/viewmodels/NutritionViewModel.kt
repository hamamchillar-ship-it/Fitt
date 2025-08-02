
package com.example.fitt.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.example.fitt.data.database.FittDatabase
import com.example.fitt.data.models.*
import com.example.fitt.services.ai.GeminiAIService
import java.util.Date

class NutritionViewModel(
    private val database: FittDatabase,
    private val aiService: GeminiAIService
) : ViewModel() {
    
    private val nutritionDao = database.nutritionDao()
    
    private val _selectedDate = MutableStateFlow(Date())
    val selectedDate = _selectedDate.asStateFlow()
    
    val todaysMeals = selectedDate.flatMapLatest { date ->
        val startOfDay = getStartOfDay(date)
        val endOfDay = getEndOfDay(date)
        nutritionDao.getMealsInRange(startOfDay, endOfDay)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )
    
    val mealPlans = nutritionDao.getAllMealPlans()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    private val _dailyNutrition = MutableStateFlow(DailyNutrition())
    val dailyNutrition = _dailyNutrition.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()
    
    init {
        observeDailyNutrition()
    }
    
    fun setSelectedDate(date: Date) {
        _selectedDate.value = date
    }
    
    fun addMeal(meal: Meal) {
        viewModelScope.launch {
            nutritionDao.insertMeal(meal)
        }
    }
    
    fun searchFoods(query: String): Flow<List<Food>> = flow {
        emit(nutritionDao.searchFoods("%$query%"))
    }
    
    fun addFoodByBarcode(barcode: String): Flow<Food?> = flow {
        emit(nutritionDao.getFoodByBarcode(barcode))
    }
    
    fun generateAIMealPlan(userProfile: UserProfile, targetCalories: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            aiService.generateMealPlan(userProfile, targetCalories)
                .onSuccess { mealPlan ->
                    nutritionDao.insertMealPlan(mealPlan)
                }
                .onFailure {
                    // Handle error
                }
            _isLoading.value = false
        }
    }
    
    private fun observeDailyNutrition() {
        viewModelScope.launch {
            todaysMeals.collect { meals ->
                val totalCalories = meals.sumOf { it.totalCalories }
                val totalCarbs = meals.sumOf { it.totalCarbs.toDouble() }.toFloat()
                val totalProtein = meals.sumOf { it.totalProtein.toDouble() }.toFloat()
                val totalFat = meals.sumOf { it.totalFat.toDouble() }.toFloat()
                
                _dailyNutrition.value = DailyNutrition(
                    calories = totalCalories,
                    carbs = totalCarbs,
                    protein = totalProtein,
                    fat = totalFat
                )
            }
        }
    }
    
    private fun getStartOfDay(date: Date): Long {
        // Implementation to get start of day timestamp
        return date.time
    }
    
    private fun getEndOfDay(date: Date): Long {
        // Implementation to get end of day timestamp
        return date.time + 24 * 60 * 60 * 1000
    }
}

data class DailyNutrition(
    val calories: Int = 0,
    val carbs: Float = 0f,
    val protein: Float = 0f,
    val fat: Float = 0f,
    val targetCalories: Int = 2000,
    val targetCarbs: Float = 250f,
    val targetProtein: Float = 150f,
    val targetFat: Float = 67f
)
