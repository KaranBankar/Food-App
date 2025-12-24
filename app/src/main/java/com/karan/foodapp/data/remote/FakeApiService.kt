package com.karan.foodapp.data.remote

import com.karan.foodapp.data.model.ApiResponse
import com.karan.foodapp.data.model.Category
import com.karan.foodapp.data.model.Restaurant
import kotlinx.coroutines.delay

class FakeApiService {
    suspend fun getHomeData(): ApiResponse {
        delay(1000)
        
        val categories = listOf(
            Category(id = 1, name = "Pizza", icon = "🍕"),
            Category(id = 2, name = "Burger", icon = "🍔"),
            Category(id = 3, name = "Biryani", icon = "🍚"),
            Category(id = 4, name = "Chinese", icon = "🍜"),
            Category(id = 5, name = "Desserts", icon = "🍰"),
            Category(id = 6, name = "North Indian", icon = "🍛"),
            Category(id = 7, name = "South Indian", icon = "🥘"),
            Category(id = 8, name = "Thai", icon = "🍲"),
            Category(id = 9, name = "Mexican", icon = "🌮"),
            Category(id = 10, name = "Japanese", icon = "🍣")
        )
        
        val restaurants = listOf(
            Restaurant(
                id = 101,
                name = "Pizza Palace",
                cuisine = "Italian",
                rating = 4.5,
                deliveryTime = "30 mins",
                priceForOne = 250,
                imageUrl = "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=400"
            ),
            Restaurant(
                id = 102,
                name = "Burger Hub",
                cuisine = "Fast Food",
                rating = 4.2,
                deliveryTime = "25 mins",
                priceForOne = 180,
                imageUrl = "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400"
            ),
            Restaurant(
                id = 103,
                name = "Spice Garden",
                cuisine = "Biryani",
                rating = 4.7,
                deliveryTime = "35 mins",
                priceForOne = 320,
                imageUrl = "https://images.unsplash.com/photo-1631452180519-c014fe946bc7?w=400"
            ),
            Restaurant(
                id = 104,
                name = "Dragon Wok",
                cuisine = "Chinese",
                rating = 4.4,
                deliveryTime = "28 mins",
                priceForOne = 220,
                imageUrl = "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400"
            ),
            Restaurant(
                id = 105,
                name = "Sweet Dreams",
                cuisine = "Desserts",
                rating = 4.6,
                deliveryTime = "20 mins",
                priceForOne = 150,
                imageUrl = "https://images.unsplash.com/photo-1551024506-0bccd828d307?w=400"
            ),
            Restaurant(
                id = 106,
                name = "Tandoor Express",
                cuisine = "North Indian",
                rating = 4.8,
                deliveryTime = "40 mins",
                priceForOne = 280,
                imageUrl = "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=400"
            ),
            Restaurant(
                id = 107,
                name = "Dosa Corner",
                cuisine = "South Indian",
                rating = 4.5,
                deliveryTime = "25 mins",
                priceForOne = 120,
                imageUrl = "https://images.unsplash.com/photo-1588168333984-ff9c8b3c11ab?w=400"
            ),
            Restaurant(
                id = 108,
                name = "Thai Delight",
                cuisine = "Thai",
                rating = 4.6,
                deliveryTime = "32 mins",
                priceForOne = 260,
                imageUrl = "https://images.unsplash.com/photo-1559314809-0d155014e29e?w=400"
            ),
            Restaurant(
                id = 109,
                name = "Taco Fiesta",
                cuisine = "Mexican",
                rating = 4.3,
                deliveryTime = "30 mins",
                priceForOne = 200,
                imageUrl = "https://images.unsplash.com/photo-1565299585323-38174c3c6a5a?w=400"
            ),
            Restaurant(
                id = 110,
                name = "Sushi Master",
                cuisine = "Japanese",
                rating = 4.7,
                deliveryTime = "35 mins",
                priceForOne = 450,
                imageUrl = "https://images.unsplash.com/photo-1579584425555-c3ce17fd4351?w=400"
            ),
            Restaurant(
                id = 111,
                name = "Mario's Pizzeria",
                cuisine = "Italian",
                rating = 4.4,
                deliveryTime = "28 mins",
                priceForOne = 280,
                imageUrl = "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=400"
            ),
            Restaurant(
                id = 112,
                name = "Burger King",
                cuisine = "Fast Food",
                rating = 4.1,
                deliveryTime = "22 mins",
                priceForOne = 190,
                imageUrl = "https://images.unsplash.com/photo-1550547660-d9450f859349?w=400"
            ),
            Restaurant(
                id = 113,
                name = "Biryani House",
                cuisine = "Biryani",
                rating = 4.9,
                deliveryTime = "38 mins",
                priceForOne = 350,
                imageUrl = "https://images.unsplash.com/photo-1633945274309-2c329f9e3f1c?w=400"
            ),
            Restaurant(
                id = 114,
                name = "Golden Dragon",
                cuisine = "Chinese",
                rating = 4.5,
                deliveryTime = "30 mins",
                priceForOne = 240,
                imageUrl = "https://images.unsplash.com/photo-1603133872878-684f208fb84b?w=400"
            ),
            Restaurant(
                id = 115,
                name = "Ice Cream Paradise",
                cuisine = "Desserts",
                rating = 4.8,
                deliveryTime = "18 mins",
                priceForOne = 130,
                imageUrl = "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=400"
            ),
            Restaurant(
                id = 116,
                name = "Curry Point",
                cuisine = "North Indian",
                rating = 4.6,
                deliveryTime = "35 mins",
                priceForOne = 270,
                imageUrl = "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=400"
            ),
            Restaurant(
                id = 117,
                name = "Idli Express",
                cuisine = "South Indian",
                rating = 4.4,
                deliveryTime = "23 mins",
                priceForOne = 110,
                imageUrl = "https://images.unsplash.com/photo-1588168333984-ff9c8b3c11ab?w=400"
            ),
            Restaurant(
                id = 118,
                name = "Pad Thai Corner",
                cuisine = "Thai",
                rating = 4.7,
                deliveryTime = "33 mins",
                priceForOne = 250,
                imageUrl = "https://images.unsplash.com/photo-1559314809-0d155014e29e?w=400"
            ),
            Restaurant(
                id = 119,
                name = "Burrito Bowl",
                cuisine = "Mexican",
                rating = 4.5,
                deliveryTime = "27 mins",
                priceForOne = 210,
                imageUrl = "https://images.unsplash.com/photo-1626700051175-6818013e1d4f?w=400"
            ),
            Restaurant(
                id = 120,
                name = "Tokyo Sushi",
                cuisine = "Japanese",
                rating = 4.8,
                deliveryTime = "40 mins",
                priceForOne = 480,
                imageUrl = "https://images.unsplash.com/photo-1579584425555-c3ce17fd4351?w=400"
            )
        )
        
        return ApiResponse(
            categories = categories,
            restaurants = restaurants
        )
    }
}

