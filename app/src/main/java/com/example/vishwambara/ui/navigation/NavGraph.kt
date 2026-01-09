package com.example.vishwambara.ui.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.vishwambara.data.SessionManager
import com.example.vishwambara.data.UserRepository
import com.example.vishwambara.data.dummyProducts
import com.example.vishwambara.ui.screens.*

@Composable
fun NavGraph(navController: NavHostController) {
    val context = LocalContext.current
    val userRepository = UserRepository(context)
    val sessionManager = SessionManager(context)
    val loginViewModel: LoginViewModel = viewModel(factory = LoginViewModelFactory(userRepository, sessionManager))
    val settingsViewModel: SettingsViewModel = viewModel(factory = SettingsViewModelFactory(userRepository, sessionManager))
    
    val isLoggedIn by sessionManager.isLoggedIn.collectAsState(initial = null)

    if (isLoggedIn == null) return

    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn == true) Screen.Location.route else Screen.Landing.route,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None }
    ) {
        composable(route = Screen.Landing.route) {
            LandingScreen(onGetStarted = { navController.navigate(Screen.Login.route) })
        }
        
        composable(route = Screen.Login.route) {
            LoginScreen(
                loginViewModel = loginViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Location.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                        popUpTo(Screen.Landing.route) { inclusive = true }
                    }
                }
            )
        }

        composable(route = Screen.Location.route) {
            LocationScreen(
                onLocationVerified = {
                    navController.navigate(Screen.ProductGrid.createRoute("dairy")) {
                        popUpTo(Screen.Location.route) { inclusive = true }
                    }
                },
                onSelectLocationManually = { navController.navigate(Screen.ManualLocation.route) },
                onNavigateToComingSoon = { navController.navigate(Screen.ComingSoon.route) }
            )
        }
        
        composable(route = Screen.ManualLocation.route) {
            ManualLocationScreen(
                onPincodeVerified = {
                    navController.navigate(Screen.ProductGrid.createRoute("dairy")) {
                        popUpTo(Screen.Location.route) { inclusive = true }
                    }
                },
                onNavigateToComingSoon = { navController.navigate(Screen.ComingSoon.route) }
            )
        }
        
        composable(
            route = Screen.ProductGrid.route,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category")
            ProductGrid(
                category = category,
                onProductClick = { product ->
                    navController.navigate(Screen.ProductDetail.createRoute(product.id))
                },
                onCartClick = { navController.navigate(Screen.Cart.route) },
                onSettingsClick = { navController.navigate(Screen.Settings.route) }
            )
        }
        
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId")
            val product = dummyProducts.find { it.id == productId }
            if (product != null) {
                CategoryDetailScreen(product = product)
            }
        }
        
        composable(route = Screen.Cart.route) {
            CartScreen(onContinueClicked = { navController.navigate(Screen.Checkout.route) })
        }
        
        composable(route = Screen.Checkout.route) {
            CheckoutScreen(
                onBackClick = { navController.popBackStack() },
                onOrderPlaced = {
                    // Navigate to Success or Settings to see order
                }
            )
        }
        
        composable(route = Screen.Settings.route) {
            SettingsScreen(
                viewModel = settingsViewModel,
                onLogout = {
                    navController.navigate(Screen.Landing.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        
        composable(route = Screen.ComingSoon.route) {
            ComingSoonScreen()
        }
    }
}
