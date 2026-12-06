package com.duemate.domain.model

data class UserSession(
    val accessToken: String,
    val userName: String,
    val email: String,
)
