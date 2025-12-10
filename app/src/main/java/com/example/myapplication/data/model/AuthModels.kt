package com.example.myapplication.data.model

data class IdCheckResponse(
    val isAvailable: Boolean
)


data class SendCodeRequest(
    val email: String
)

data class VerifyCodeRequest(
    val email: String,
    val verificationCode: String
)

data class AuthSuccessResponse(
    val userId: Long,
    val message: String? = null
)