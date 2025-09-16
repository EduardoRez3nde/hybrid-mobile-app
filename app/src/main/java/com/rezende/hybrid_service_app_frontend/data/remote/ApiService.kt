package com.rezende.hybrid_service_app_frontend.data.remote

import com.rezende.hybrid_service_app_frontend.data.remote.dto.CnhRegisterRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.DriverProfileResponse
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.LoginResponse
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterRequest
import com.rezende.hybrid_service_app_frontend.data.remote.dto.RegisterResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("users/register/driver")
    suspend fun registerDriver(@Body request: RegisterRequest): RegisterResponse

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("drivers/onboard")
    suspend fun submitOnboarding(@Body request: CnhRegisterRequest): DriverProfileResponse
}