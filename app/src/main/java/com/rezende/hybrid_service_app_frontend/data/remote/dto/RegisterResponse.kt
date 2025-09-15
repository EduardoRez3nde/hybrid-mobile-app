package com.rezende.hybrid_service_app_frontend.data.remote.dto

data class RegisterResponse(
    val id: String,
    val name: String,
    val email: String,
    val role: String,
    val accountStatus: String
)