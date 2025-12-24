package com.karan.foodapp.data.remote

import com.karan.foodapp.data.model.ApiResponse
import retrofit2.http.GET

interface ApiService {
    @GET("food-delivery-home")
    suspend fun getHomeData(): ApiResponse
}

