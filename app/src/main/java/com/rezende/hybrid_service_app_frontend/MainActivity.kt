package com.rezende.hybrid_service_app_frontend

import android.os.Bundle
import android.view.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.rezende.hybrid_service_app_frontend.ui.register.RegisterScreen
import com.rezende.hybrid_service_app_frontend.data.remote.RetrofitInstance
import com.rezende.hybrid_service_app_frontend.data.repositories.UserRepository
import com.rezende.hybrid_service_app_frontend.ui.dashboard.DriverDashboardViewModel
import com.rezende.hybrid_service_app_frontend.ui.dashboard.DriverDashboardViewModelFactory
import com.rezende.hybrid_service_app_frontend.ui.login.LoginViewModel
import com.rezende.hybrid_service_app_frontend.ui.login.LoginViewModelFactory
import com.rezende.hybrid_service_app_frontend.ui.navigation.AppNavigation
import com.rezende.hybrid_service_app_frontend.ui.register.RegisterViewModel
import com.rezende.hybrid_service_app_frontend.ui.register.RegisterViewModelFactory
import kotlin.getValue

class MainActivity : ComponentActivity() {
    private val apiService by lazy { RetrofitInstance.api }

    private val userRepository by lazy { UserRepository(apiService) }

    private val registerViewModel: RegisterViewModel by viewModels {
        RegisterViewModelFactory(userRepository)
    }

    private val loginViewModel: LoginViewModel by viewModels {
        LoginViewModelFactory(userRepository)
    }

    private val homeDriverViewModel: DriverDashboardViewModel by viewModels {
        DriverDashboardViewModelFactory(userRepository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(modifier = Modifier.fillMaxWidth()) {
                AppNavigation(
                    registerViewModel,
                    loginViewModel,
                    homeDriverViewModel
                )
            }
        }
    }
}