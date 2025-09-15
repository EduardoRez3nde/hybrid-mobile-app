package com.rezende.hybrid_service_app_frontend.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginResponse(

    @SerializedName("access_token")
    val token: String,

    @SerializedName("expires_in")
    val expireIn: String

)