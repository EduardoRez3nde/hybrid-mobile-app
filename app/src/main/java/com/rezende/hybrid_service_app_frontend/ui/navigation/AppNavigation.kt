package com.rezende.hybrid_service_app_frontend.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rezende.hybrid_service_app_frontend.ui.login.LoginScreen
import com.rezende.hybrid_service_app_frontend.ui.login.LoginViewModel
import com.rezende.hybrid_service_app_frontend.ui.register.RegisterScreen
import com.rezende.hybrid_service_app_frontend.ui.register.RegisterViewModel


sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object Profile : Screen("profile_screen")
    object Register : Screen("register_screen")
    object Login : Screen("login_screen")
}

@Composable
fun AppNavigation(
    registerViewModel: RegisterViewModel,
    loginViewModel: LoginViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(route = Screen.Register.route) {
            RegisterScreen(
                navController = navController,
                viewModel = registerViewModel
            )
        }
        composable(route = Screen.Login.route) {
            LoginScreen(
                navController = navController,
                viewModel = loginViewModel
            )
        }
    }
}