package com.rezende.hybrid_service_app_frontend.data.remote.dto

import kotlin.time.ExperimentalTime
import kotlin.time.Instant

data class DriverProfileResponse @OptIn(ExperimentalTime::class) constructor(
    val userId: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val cnhNumber: String,
    val approvalStatus: String,
    val operationalStatus: String,
    val hasApprovedVehicle: Boolean,
    val cratedAt: Instant
)