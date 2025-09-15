package com.rezende.hybrid_service_app_frontend.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginResponse
import com.rezende.hybrid_service_app_frontend.data.repositories.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModelFactory(private val repository: UserRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

sealed class LoginResult {
    object Loading : LoginResult()
    data class Success(val response: LoginResponse) : LoginResult()
    data class Error(val message: String?) : LoginResult()
    object Idle : LoginResult()
}

class LoginViewModel(private val repository: UserRepository) : ViewModel() {

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    private val _password = MutableStateFlow("")

    val password = _password.asStateFlow()

    private val _loginState = MutableStateFlow<LoginResult>(LoginResult.Idle)

    val loginState = _loginState.asStateFlow()

    fun onEmailChange(newEmail: String) {
        _email.value = newEmail
    }

    fun onPasswordChange(newPassword: String) {
        _password.value = newPassword
    }

    fun loginUser() {
        viewModelScope.launch {
            _loginState.value = LoginResult.Loading
            try {
                val request = LoginRequest(username = _email.value, password = _password.value)
                val response = repository.login(request)
                _loginState.value = LoginResult.Success(response)
            } catch (e: Exception) {
                _loginState.value = LoginResult.Error(e.message)
                e.printStackTrace()
            }
        }
    }
}