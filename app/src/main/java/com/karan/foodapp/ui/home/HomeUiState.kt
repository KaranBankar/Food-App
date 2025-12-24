package com.karan.foodapp.ui.home

import com.karan.foodapp.data.model.Category
import com.karan.foodapp.data.model.Restaurant

data class HomeUiState(
    val isLoading: Boolean = false,
    val categories: List<Category> = emptyList(),
    val allRestaurants: List<Restaurant> = emptyList(),
    val filteredRestaurants: List<Restaurant> = emptyList(),
    val error: String? = null,
    val searchQuery: String = "",
    val selectedCategoryId: Int? = null
)

