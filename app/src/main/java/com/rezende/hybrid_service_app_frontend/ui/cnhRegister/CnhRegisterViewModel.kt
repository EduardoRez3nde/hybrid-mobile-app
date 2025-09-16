package com.rezende.hybrid_service_app_frontend.ui.cnhRegister

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.rezende.hybrid_service_app_frontend.data.remote.dto.CnhRegisterRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.DriverProfileResponse
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterResponse
import com.rezende.hybrid_service_app_frontend.data.repositories.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CnhRegisterViewModelFactory(private val repository: UserRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CnhRegisterViewModelFactory::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CnhRegisterViewModelFactory(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class CnhRegisterViewModel(private val repository: UserRepository): ViewModel() {

    private val _cnhNumber: MutableStateFlow<String> = MutableStateFlow("")

    val cnhNumber: StateFlow<String> = _cnhNumber.asStateFlow()

    fun onCnhNumberChange(number: String) { _cnhNumber.value = number }

    fun registerCustomer() {
        viewModelScope.launch {
            try {
                val request: CnhRegisterRequest = CnhRegisterRequest(
                    cnhNumber = _cnhNumber.value,
                )
                val response: DriverProfileResponse = repository.cnhRegister(request)
                _cnhNumber.value = response.cnhNumber
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}