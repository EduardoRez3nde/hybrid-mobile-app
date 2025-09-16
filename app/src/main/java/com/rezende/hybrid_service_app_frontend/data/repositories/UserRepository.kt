package com.rezende.hybrid_service_app_frontend.data.repositories

import com.rezende.hybrid_service_app_frontend.data.remote.ApiService
import com.rezende.hybrid_service_app_frontend.data.remote.dto.CnhRegisterRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.DriverProfileResponse
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginResponse
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterResponse

class UserRepository(private val api: ApiService) {

    suspend fun registerDriver(request: RegisterRequest): RegisterResponse {
        return api.registerDriver(request)
    }

    suspend fun login(request: LoginRequest): LoginResponse {
        return api.login(request)
    }

    suspend fun cnhRegister(request: CnhRegisterRequest): DriverProfileResponse {
        return api.submitOnboarding(request)
    }
}