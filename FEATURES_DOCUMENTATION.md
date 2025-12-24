# Food Delivery App - Developed Features & Implementation

## 📱 Project Overview
A modern Food Delivery Android application built with Jetpack Compose following MVVM architecture and clean code practices.

---

## 🏗️ Architecture & Tech Stack

### Architecture Pattern: MVVM (Model-View-ViewModel)
- **Data Layer**: Models, Repository, API Service
- **Domain Layer**: Business Logic (ViewModel)
- **UI Layer**: Jetpack Compose Screens

### Technologies Used:
- **Jetpack Compose** - Modern declarative UI
- **ViewModel** - State management
- **StateFlow** - Reactive state handling
- **Coroutines** - Asynchronous operations
- **Material 3** - Modern design system
- **Coil** - Image loading library
- **Retrofit** - API client (configured but using fake API)

---

## ✨ Developed Features

### 1. **Search Functionality**
**Location**: `HomeViewModel.kt`, `HomeScreen.kt`

**How it was developed**:
- Created `updateSearchQuery()` function in ViewModel
- Implemented real-time filtering using `applyFilters()` method
- Search filters restaurants by:
  - Restaurant name (case-insensitive)
  - Cuisine type (case-insensitive)
- Uses Kotlin's `contains()` method with `ignoreCase = true`
- Updates `filteredRestaurants` in UI state
- Search bar uses Material 3 `TextField` with search icon
- Shows "No restaurants found" message when search returns empty results
- Displays search result count in header

**Code Flow**:
```
User types → updateSearchQuery() → applyFilters() → Updates filteredRestaurants → UI recomposes
```

---

### 2. **Category Filtering**
**Location**: `HomeViewModel.kt`, `HomeScreen.kt`

**How it was developed**:
- Created `selectCategory()` function in ViewModel
- Implemented category-to-cuisine mapping in `applyFilters()`
- Each category maps to specific cuisine types:
  - Pizza → Italian cuisine
  - Burger → Fast Food cuisine
  - Biryani → Biryani cuisine
  - Chinese → Chinese cuisine
  - etc.
- Visual feedback: Selected categories highlighted with primary color
- Toggle functionality: Tap again to deselect
- Works in combination with search (both filters apply simultaneously)
- Uses `when` expression for category matching

**Visual Implementation**:
- Category items use `clickable` modifier with ripple effect
- Selected state changes background color and text color
- Uses Material 3 color scheme for theming

---

### 3. **Restaurant List with Attractive Cards**
**Location**: `HomeScreen.kt` - `RestaurantCard()` composable

**How it was developed**:
- Redesigned from horizontal to vertical card layout
- **Full-width hero image** (200dp height) at top
- **Rating badge overlay** on image (top-right corner)
  - White semi-transparent background
  - Star emoji + rating value
  - Rounded corners (20dp)
- **Gradient overlay** on image for depth
  - Uses `Brush.verticalGradient()` 
  - Transparent to black gradient at bottom
- **Information section** below image:
  - Restaurant name (bold, large typography)
  - Cuisine type (medium, secondary color)
  - Delivery time with clock emoji
  - Price badge with primary container color
- **Modern styling**:
  - 16dp rounded corners
  - Subtle elevation (2dp)
  - Proper spacing and padding (16dp)
  - Material 3 color scheme

**Image Loading**:
- Uses Coil's `AsyncImage` composable
- `ContentScale.Crop` for proper image fitting
- Handles image loading asynchronously

---

### 4. **Category Section (Horizontal Scroll)**
**Location**: `HomeScreen.kt` - `CategorySection()` and `CategoryItem()` composables

**How it was developed**:
- Uses `LazyRow` for horizontal scrolling
- Each category displays:
  - Circular icon container (64dp)
  - Emoji icon (32sp)
  - Category name below
- **Selection state**:
  - Selected: Primary color background
  - Unselected: Primary container color
  - Text color changes based on selection
- **Clickable interaction**:
  - Uses `clickable` modifier with ripple effect
  - `MutableInteractionSource` for interaction handling
  - `rememberRipple()` for Material ripple animation
- Spacing: 16dp between items, 4dp horizontal padding

---

### 5. **Bottom Navigation Bar**
**Location**: `HomeScreen.kt` - Scaffold bottomBar

**How it was developed**:
- Uses Material 3 `NavigationBar` component
- 4 navigation items:
  - Home (Icons.Default.Home)
  - Search (Icons.Default.Search)
  - Orders (Icons.Default.List)
  - Profile (Icons.Default.Person)
- State management with `remember { mutableIntStateOf(0) }`
- Selected tab highlighted automatically
- Icons from Material Icons library
- Labels below icons

---

### 6. **Loading State**
**Location**: `HomeViewModel.kt`, `HomeScreen.kt`

**How it was developed**:
- `isLoading` boolean in `HomeUiState`
- Set to `true` when API call starts
- Set to `false` when data received or error occurs
- UI shows `CircularProgressIndicator` centered on screen
- Uses Material 3's default progress indicator

**Implementation**:
```kotlin
when {
    uiState.isLoading -> CircularProgressIndicator()
    // ... other states
}
```

---

### 7. **Error Handling**
**Location**: `HomeViewModel.kt`, `HomeScreen.kt` - `ErrorScreen()` composable

**How it was developed**:
- Catches exceptions in repository
- Different error types handled:
  - `HttpException` - Shows HTTP code and message
  - Other exceptions - Shows exception message
- Error state stored in `HomeUiState.error`
- `ErrorScreen` composable displays:
  - "Error" heading
  - Error message
  - "Retry" button
- Retry button calls `viewModel.fetchHomeData()`
- Uses Material 3 error color scheme

---

### 8. **Fake API Service**
**Location**: `FakeApiService.kt`

**How it was developed**:
- Created `FakeApiService` class (no interface needed)
- Returns hardcoded data matching API response structure
- Simulates network delay with `delay(1000)` (1 second)
- **Data provided**:
  - 10 categories with emoji icons
  - 20 restaurants with:
    - Real Unsplash image URLs
    - Varied ratings (4.1 - 4.9)
    - Different delivery times
    - Various price points
    - Multiple cuisine types
- Returns `ApiResponse` data class
- No actual network calls - all data is in-memory

**Why Fake API?**:
- No dependency on external APIs
- Works offline
- Consistent data for testing
- Fast development

---

### 9. **Repository Pattern**
**Location**: `FoodRepository.kt`

**How it was developed**:
- Single responsibility: Data fetching
- Uses `FakeApiService` to get data
- Returns `Result<ApiResponse>` for error handling
- Wraps exceptions in `Result.failure()`
- Success returns `Result.success()`
- Logging for debugging

**Benefits**:
- Separation of concerns
- Easy to swap API implementations
- Centralized error handling
- Testable code

---

### 10. **State Management with StateFlow**
**Location**: `HomeViewModel.kt`, `HomeUiState.kt`

**How it was developed**:
- `HomeUiState` data class holds all UI state:
  - `isLoading` - Loading indicator
  - `categories` - List of categories
  - `allRestaurants` - Complete restaurant list
  - `filteredRestaurants` - Filtered restaurant list
  - `error` - Error message (nullable)
  - `searchQuery` - Current search text
  - `selectedCategoryId` - Selected category (nullable)
- `MutableStateFlow` in ViewModel (private)
- Public `StateFlow` exposed via `asStateFlow()`
- UI observes state with `collectAsState()`
- State updates trigger UI recomposition

**State Updates**:
- Immutable updates using `copy()`
- All state changes go through ViewModel
- Reactive UI updates automatically

---

### 11. **Material 3 Theming**
**Location**: `ui/theme/` package

**How it was developed**:
- Created theme files:
  - `Color.kt` - Color definitions
  - `Type.kt` - Typography definitions
  - `Theme.kt` - Theme composable
- Supports light and dark themes
- Dynamic color support (Android 12+)
- Material 3 color scheme
- Custom typography styles

**Usage**:
- `MaterialTheme.colorScheme.primary`
- `MaterialTheme.typography.titleLarge`
- Automatic theme switching

---

### 12. **Image Loading with Coil**
**Location**: `HomeScreen.kt` - `RestaurantCard()`

**How it was developed**:
- Added Coil dependency in `build.gradle.kts`
- Uses `AsyncImage` composable from Coil
- Handles image loading asynchronously
- Automatic caching
- Error handling built-in
- `ContentScale.Crop` for proper image display
- Loads from Unsplash URLs

---

### 13. **Logging for Debugging**
**Location**: `RetrofitInstance.kt`, `FoodRepository.kt`, `HomeViewModel.kt`

**How it was developed**:
- Added Android `Log` statements throughout
- Different log levels:
  - `Log.d()` - Debug information
  - `Log.e()` - Error information
- Tags for filtering:
  - `RetrofitInstance`
  - `FoodRepository`
  - `HomeViewModel`
- Logs API calls, responses, errors
- Helps with debugging and monitoring

---

## 📦 Project Structure

```
app/src/main/java/com/karan/foodapp/
├── data/
│   ├── model/
│   │   ├── ApiResponse.kt      # API response structure
│   │   ├── Category.kt          # Category data model
│   │   └── Restaurant.kt        # Restaurant data model
│   ├── remote/
│   │   ├── ApiService.kt        # Retrofit interface (not used)
│   │   ├── FakeApiService.kt    # Fake API implementation
│   │   └── RetrofitInstance.kt # Retrofit setup (not used)
│   └── repository/
│       └── FoodRepository.kt    # Repository for data fetching
├── ui/
│   ├── home/
│   │   ├── HomeScreen.kt        # Main UI composable
│   │   ├── HomeViewModel.kt     # ViewModel with business logic
│   │   └── HomeUiState.kt       # UI state data class
│   └── theme/
│       ├── Color.kt             # Theme colors
│       ├── Theme.kt             # Theme composable
│       └── Type.kt               # Typography
└── MainActivity.kt              # Entry point
```

---

## 🔄 Data Flow

1. **App Launch**:
   ```
   MainActivity → HomeScreen → HomeViewModel.init() → fetchHomeData()
   ```

2. **Data Fetching**:
   ```
   ViewModel → Repository → FakeApiService → Returns Data
   ```

3. **State Update**:
   ```
   Repository Result → ViewModel updates StateFlow → UI observes → Recomposition
   ```

4. **User Interaction**:
   ```
   User Search/Category → ViewModel.applyFilters() → Updates filteredRestaurants → UI updates
   ```

---

## 🎨 UI Components

### Composable Functions:
1. **HomeScreen** - Main screen with Scaffold
2. **SearchBar** - Search input field
3. **CategorySection** - Horizontal category list
4. **CategoryItem** - Individual category card
5. **RestaurantCard** - Restaurant card with image
6. **ErrorScreen** - Error state display

---

## 🚀 Key Implementation Details

### MVVM Pattern:
- **Model**: Data classes (Category, Restaurant, ApiResponse)
- **View**: Jetpack Compose UI (HomeScreen)
- **ViewModel**: HomeViewModel with StateFlow

### Reactive Programming:
- StateFlow for state management
- `collectAsState()` for observing state
- Automatic UI updates on state changes

### Clean Code Practices:
- Separation of concerns
- Single responsibility principle
- Immutable data classes
- Function composition
- No comments (as requested)

### Error Handling:
- Result type for success/failure
- Try-catch blocks
- User-friendly error messages
- Retry functionality

---

## 📊 Statistics

- **Total Restaurants**: 20
- **Total Categories**: 10
- **Compose Composables**: 6
- **Data Models**: 3
- **Architecture Layers**: 3 (Data, Domain, UI)

---

## ✅ Features Summary

1. ✅ Search functionality with real-time filtering
2. ✅ Category filtering with visual feedback
3. ✅ Attractive restaurant cards with images
4. ✅ Horizontal scrolling categories
5. ✅ Bottom navigation bar
6. ✅ Loading states
7. ✅ Error handling with retry
8. ✅ Fake API with 20 restaurants
9. ✅ Material 3 design
10. ✅ Image loading with Coil
11. ✅ StateFlow for reactive state
12. ✅ MVVM architecture
13. ✅ Clean code structure
14. ✅ Logging for debugging

---

## 🎯 Future Enhancements (Not Implemented)

- Restaurant detail screen
- Order placement
- User profile
- Cart functionality
- Payment integration
- Real API integration
- Offline caching
- Pull-to-refresh

---

**Project Status**: ✅ Complete and Ready for Submission

