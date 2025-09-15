package com.rezende.hybrid_service_app_frontend.ui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterResponse
import com.rezende.hybrid_service_app_frontend.data.repositories.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegisterViewModelFactory(private val repository: UserRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RegisterViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RegisterViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class RegisterViewModel(private val repository: UserRepository): ViewModel() {

    private val _firstName: MutableStateFlow<String> = MutableStateFlow("")

    val firstName: StateFlow<String> = _firstName.asStateFlow()

    private val _lastName: MutableStateFlow<String> = MutableStateFlow("")

    val lastName: StateFlow<String> = _lastName.asStateFlow()

    private val _email: MutableStateFlow<String> = MutableStateFlow("")

    val email: StateFlow<String> = _email.asStateFlow()

    private val _password: MutableStateFlow<String> = MutableStateFlow("")

    val password: StateFlow<String> = _password.asStateFlow()

    private val _registerState: MutableStateFlow<RegisterResponse?> = MutableStateFlow<RegisterResponse?>(null)

    val registerState: StateFlow<RegisterResponse?> = _registerState.asStateFlow()

    fun onFirstNameChange(name: String) { _firstName.value = name }
    fun onLastNameChange(name: String) { _lastName.value = name }
    fun onEmailChange(newEmail: String) { _email.value = newEmail }
    fun onPasswordChange(newPassword: String) { _password.value = newPassword }

    fun registerCustomer() {
        viewModelScope.launch {
            try {
                val request: RegisterRequest = RegisterRequest(
                    firstName = _firstName.value,
                    lastName = _lastName.value,
                    email = _email.value,
                    password = _password.value
                )
                val response: RegisterResponse = repository.registerCustomer(request)
                _registerState.value = response
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}