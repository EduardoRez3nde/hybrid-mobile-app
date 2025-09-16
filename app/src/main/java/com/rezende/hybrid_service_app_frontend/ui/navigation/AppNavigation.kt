package com.rezende.hybrid_service_app_frontend.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rezende.hybrid_service_app_frontend.ui.dashboard.DriverDashboardScreen
import com.rezende.hybrid_service_app_frontend.ui.dashboard.DriverDashboardViewModel
import com.rezende.hybrid_service_app_frontend.ui.login.LoginScreen
import com.rezende.hybrid_service_app_frontend.ui.login.LoginViewModel
import com.rezende.hybrid_service_app_frontend.ui.register.RegisterScreen
import com.rezende.hybrid_service_app_frontend.ui.register.RegisterViewModel

/**
 * Representa as telas do aplicativo com suas rotas de navegação.
 *
 * @property route Caminho único associado à tela, usado pelo NavController.
 */
sealed class Screen(val route: String) {

    /** Tela inicial do motorista (dashboard). */
    object HomeDriver : Screen("home_driver_screen")

    /** Tela de perfil do usuário. */
    object Profile : Screen("profile_screen")

    /** Tela de registro de novos usuários. */
    object Register : Screen("register_screen")

    /** Tela de login de usuários existentes. */
    object Login : Screen("login_screen")
}

/**
 * Composable que gerencia a navegação entre as telas do aplicativo.
 *
 * @param registerViewModel ViewModel usado na tela de registro.
 * @param loginViewModel ViewModel usado na tela de login.
 * @param homeDriverViewModel ViewModel usado na tela de dashboard do motorista.
 */
@Composable
fun AppNavigation(
    registerViewModel: RegisterViewModel,
    loginViewModel: LoginViewModel,
    homeDriverViewModel: DriverDashboardViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        // Tela de registro
        composable(route = Screen.Register.route) {
            RegisterScreen(
                navController = navController,
                viewModel = registerViewModel
            )
        }

        // Tela de login
        composable(route = Screen.Login.route) {
            LoginScreen(
                navController = navController,
                viewModel = loginViewModel
            )
        }

        // Tela principal do motorista (dashboard)
        composable(route = Screen.HomeDriver.route) {
            DriverDashboardScreen(
                viewModel = homeDriverViewModel
            )
        }
    }
}
