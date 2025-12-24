package com.karan.foodapp.data.repository

import android.util.Log
import com.karan.foodapp.data.model.ApiResponse
import com.karan.foodapp.data.remote.FakeApiService

class FoodRepository {
    private val TAG = "FoodRepository"
    private val fakeApiService = FakeApiService()

    suspend fun getHomeData(): Result<ApiResponse> {
        return try {
            Log.d(TAG, "Fetching data from fake API service")
            val response = fakeApiService.getHomeData()
            Log.d(TAG, "Data fetched successfully. Categories: ${response.categories.size}, Restaurants: ${response.restaurants.size}")
            Result.success(response)
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching data: ${e.message}")
            e.printStackTrace()
            Result.failure(e)
        }
    }
}

