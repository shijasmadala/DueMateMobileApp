package com.duemate.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    val email: String,
    val password: String,
)

@Serializable
data class RegisterRequestDto(
    val email: String,
    val password: String,
    @SerialName("display_name") val displayName: String,
    val timezone: String,
)

@Serializable
data class TokenResponseDto(
    @SerialName("access_token") val accessToken: String,
    @SerialName("token_type") val tokenType: String = "bearer",
    @SerialName("user_name") val userName: String,
    val email: String,
)

@Serializable
data class UserResponseDto(
    val id: String,
    val email: String,
    @SerialName("display_name") val displayName: String,
    val timezone: String,
    @SerialName("created_at") val createdAt: String,
)
