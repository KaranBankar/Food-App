package com.karan.foodapp.ui.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karan.foodapp.data.repository.FoodRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException

class HomeViewModel : ViewModel() {
    private val TAG = "HomeViewModel"
    private val repository = FoodRepository()

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        Log.d(TAG, "HomeViewModel initialized, fetching data...")
        fetchHomeData()
    }

    fun fetchHomeData() {
        viewModelScope.launch {
            Log.d(TAG, "fetchHomeData() called")
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            repository.getHomeData().fold(
                onSuccess = { response ->
                    Log.d(TAG, "Data fetched successfully")
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        categories = response.categories,
                        allRestaurants = response.restaurants,
                        filteredRestaurants = response.restaurants,
                        error = null
                    )
                },
                onFailure = { exception ->
                    val errorMessage = when (exception) {
                        is HttpException -> {
                            val code = exception.code()
                            val message = exception.message()
                            Log.e(TAG, "HTTP Exception: Code=$code, Message=$message")
                            "HTTP $code: ${message ?: "Not Found"}"
                        }
                        else -> {
                            Log.e(TAG, "Error: ${exception.javaClass.simpleName} - ${exception.message}")
                            exception.message ?: "Unknown error occurred"
                        }
                    }
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = errorMessage
                    )
                }
            )
        }
    }

    fun updateSearchQuery(query: String) {
        applyFilters(query, _uiState.value.selectedCategoryId)
    }

    fun selectCategory(categoryId: Int?) {
        applyFilters(_uiState.value.searchQuery, categoryId)
    }

    private fun applyFilters(query: String, categoryId: Int?) {
        var filtered = _uiState.value.allRestaurants

        if (categoryId != null) {
            val category = _uiState.value.categories.find { it.id == categoryId }
            val categoryName = category?.name?.lowercase() ?: ""
            
            filtered = filtered.filter { restaurant ->
                when (categoryName) {
                    "pizza" -> restaurant.cuisine.contains("Italian", ignoreCase = true)
                    "burger" -> restaurant.cuisine.contains("Fast Food", ignoreCase = true)
                    "biryani" -> restaurant.cuisine.contains("Biryani", ignoreCase = true)
                    "chinese" -> restaurant.cuisine.contains("Chinese", ignoreCase = true)
                    "desserts" -> restaurant.cuisine.contains("Desserts", ignoreCase = true)
                    "north indian" -> restaurant.cuisine.contains("North Indian", ignoreCase = true)
                    "south indian" -> restaurant.cuisine.contains("South Indian", ignoreCase = true)
                    "thai" -> restaurant.cuisine.contains("Thai", ignoreCase = true)
                    "mexican" -> restaurant.cuisine.contains("Mexican", ignoreCase = true)
                    "japanese" -> restaurant.cuisine.contains("Japanese", ignoreCase = true)
                    else -> false
                }
            }
        }

        if (query.isNotBlank()) {
            filtered = filtered.filter { restaurant ->
                restaurant.name.contains(query, ignoreCase = true) ||
                restaurant.cuisine.contains(query, ignoreCase = true)
            }
        }

        _uiState.value = _uiState.value.copy(
            searchQuery = query,
            selectedCategoryId = categoryId,
            filteredRestaurants = filtered
        )
    }
}

