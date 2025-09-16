package com.rezende.hybrid_service_app_frontend.ui.login

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.rezende.hybrid_service_app_frontend.data.remote.ApiService
import com.rezende.hybrid_service_app_frontend.data.remote.dto.CnhRegisterRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.DriverProfileResponse
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginResponse
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterResponse
import com.rezende.hybrid_service_app_frontend.data.repositories.UserRepository
import com.rezende.hybrid_service_app_frontend.ui.navigation.Screen

/**
 * Tela de login principal.
 *
 * Exibe os campos de e-mail e senha, botão de login, link para cadastro
 * e trata o estado de login via [LoginViewModel].
 *
 * @param navController Usado para navegação entre telas.
 * @param viewModel ViewModel responsável pela lógica de login.
 */
@Composable
fun LoginScreen(navController: NavController, viewModel: LoginViewModel) {

    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val loginResult by viewModel.loginState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(70.dp))

        // Título da tela
        Text(
            text = "Driver Login",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Start
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Campo de e-mail
        OutlinedTextField(
            value = email,
            onValueChange = { viewModel.onEmailChange(it) },
            placeholder = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Gray,
                unfocusedIndicatorColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Campo de senha
        OutlinedTextField(
            value = password,
            onValueChange = { viewModel.onPasswordChange(it) },
            placeholder = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Gray,
                unfocusedIndicatorColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Link "Esqueceu a senha?"
        Text(
            text = "Forgot password?",
            color = Color.White,
            fontSize = 12.sp,
            modifier = Modifier
                .align(Alignment.End)
                .clickable { /* navController.navigate(Screen.ForgotPassword.route) */ }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { viewModel.loginUser() },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107))
        ) {
            Text("Login", color = Color.Black, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // SocialLoginRow()

        Spacer(modifier = Modifier.height(24.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("New user?", color = Color.White, fontSize = 14.sp)
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Create account",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        HandleLoginResult(result = loginResult, navController = navController)
    }
}

/**
 * Composable responsável por tratar os diferentes estados do login.
 *
 * @param result Estado atual do login.
 * @param navController Usado para redirecionar em caso de sucesso.
 */
@Composable
fun HandleLoginResult(result: LoginResult, navController: NavController) {
    when (result) {
        is LoginResult.Loading -> CircularProgressIndicator(color = Color(0xFFFFC107))

        is LoginResult.Success -> {
            Text("Login bem-sucedido!", color = Color.Green)
            Text("Token: ${result.response.token}")
            LaunchedEffect(Unit) {
                navController.navigate(Screen.HomeDriver.route) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
            }
        }

        is LoginResult.Error -> {
            Text(
                text = result.message ?: "Ocorreu um erro desconhecido",
                color = Color.Red,
                textAlign = TextAlign.Center
            )
        }

        is LoginResult.Idle -> { /* Estado inicial, não faz nada */ }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    val fakeApiService: ApiService = object : ApiService {
        suspend fun registerCustomer(request: RegisterRequest): RegisterResponse {
            TODO("Not yet implemented for Preview")
        }

        override suspend fun registerDriver(request: RegisterRequest): RegisterResponse {
            TODO("Not yet implemented for Preview")
        }

        override suspend fun login(request: LoginRequest): LoginResponse {
            TODO("Not yet implemented")
        }

        override suspend fun submitOnboarding(request: CnhRegisterRequest): DriverProfileResponse {
            TODO("Not yet implemented")
        }
    }

    val fakeUserRepository = UserRepository(fakeApiService)
    val fakeLoginViewModel = LoginViewModel(fakeUserRepository)

    LoginScreen(
        navController = rememberNavController(),
        viewModel = fakeLoginViewModel
    )
}
