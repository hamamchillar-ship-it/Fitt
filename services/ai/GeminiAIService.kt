
package com.example.fitt.services.ai

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST
import com.example.fitt.data.models.*

class GeminiAIService {
    
    private val apiKey = "AIzaSyD_snLnLrb8GKG_rp8TVXXc8sjO-kghDXA"
    
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://generativelanguage.googleapis.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    
    private val api = retrofit.create(GeminiAPI::class.java)
    
    suspend fun generatePersonalizedWorkout(userProfile: UserProfile): Result<Workout> {
        return try {
            val prompt = buildWorkoutPrompt(userProfile)
            val response = api.generateContent(
                GeminiRequest(
                    contents = listOf(
                        Content(
                            parts = listOf(Part(text = prompt))
                        )
                    )
                ),
                "Bearer $apiKey"
            )
            
            val workoutData = parseWorkoutResponse(response.candidates.first().content.parts.first().text)
            Result.success(workoutData)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun generateMealPlan(userProfile: UserProfile, targetCalories: Int): Result<MealPlan> {
        return try {
            val prompt = buildMealPlanPrompt(userProfile, targetCalories)
            val response = api.generateContent(
                GeminiRequest(
                    contents = listOf(
                        Content(
                            parts = listOf(Part(text = prompt))
                        )
                    )
                ),
                "Bearer $apiKey"
            )
            
            val mealPlan = parseMealPlanResponse(response.candidates.first().content.parts.first().text)
            Result.success(mealPlan)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    suspend fun getCoachingAdvice(userStats: String): Result<String> {
        return try {
            val prompt = "As a fitness coach, provide motivational advice based on these stats: $userStats"
            val response = api.generateContent(
                GeminiRequest(
                    contents = listOf(
                        Content(
                            parts = listOf(Part(text = prompt))
                        )
                    )
                ),
                "Bearer $apiKey"
            )
            
            Result.success(response.candidates.first().content.parts.first().text)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    private fun buildWorkoutPrompt(userProfile: UserProfile): String {
        return """
            Create a personalized workout plan for:
            - Age: ${userProfile.age}
            - Fitness Level: ${userProfile.fitnessLevel}
            - Goals: ${userProfile.goals.joinToString(", ")}
            - Health Conditions: ${userProfile.healthConditions.joinToString(", ")}
            
            Return as JSON with workout name, description, type, duration, difficulty, and exercises array.
            Each exercise should have: name, sets, reps, instructions.
        """.trimIndent()
    }
    
    private fun buildMealPlanPrompt(userProfile: UserProfile, targetCalories: Int): String {
        return """
            Create a meal plan for:
            - Target Calories: $targetCalories
            - Goals: ${userProfile.goals.joinToString(", ")}
            - Weight: ${userProfile.weight}kg
            
            Return as JSON with meal plan name, description, target macros, and meals array.
            Include breakfast, lunch, dinner, and snacks.
        """.trimIndent()
    }
    
    private fun parseWorkoutResponse(response: String): Workout {
        // Parse JSON response and create Workout object
        // This is a simplified version - you'd use Gson for proper parsing
        return Workout(
            id = java.util.UUID.randomUUID().toString(),
            name = "AI Generated Workout",
            description = "Personalized workout based on your profile",
            type = WorkoutType.STRENGTH,
            duration = 45,
            difficulty = DifficultyLevel.MEDIUM,
            exercises = emptyList()
        )
    }
    
    private fun parseMealPlanResponse(response: String): MealPlan {
        // Parse JSON response and create MealPlan object
        return MealPlan(
            id = java.util.UUID.randomUUID().toString(),
            name = "AI Generated Meal Plan",
            description = "Personalized meal plan based on your goals",
            targetCalories = 2000,
            targetCarbs = 250f,
            targetProtein = 150f,
            targetFat = 67f,
            meals = emptyList()
        )
    }
}

interface GeminiAPI {
    @Headers("Content-Type: application/json")
    @POST("v1beta/models/gemini-pro:generateContent")
    suspend fun generateContent(
        @Body request: GeminiRequest,
        @retrofit2.http.Header("Authorization") auth: String
    ): GeminiResponse
}

data class GeminiRequest(
    val contents: List<Content>
)

data class Content(
    val parts: List<Part>
)

data class Part(
    val text: String
)

data class GeminiResponse(
    val candidates: List<Candidate>
)

data class Candidate(
    val content: Content
)
