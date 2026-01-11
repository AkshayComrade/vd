package com.example.vishwambara.ui.navigation

sealed class Screen(val route: String) {
    object Landing : Screen("landing_screen")
    object Location : Screen("location_screen")
    object ManualLocation : Screen("manual_location_screen")
    object Login : Screen("login_screen")
    object ProductGrid : Screen("product_grid/{category}") {
        fun createRoute(category: String) = "product_grid/$category"
    }
    object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }
    object Cart : Screen("cart_screen")
    object Checkout : Screen("checkout_screen")
    object ComingSoon : Screen("coming_soon_screen")
    object Settings : Screen("settings_screen")
}
