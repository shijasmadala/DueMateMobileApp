package com.duemate.core.network

fun interface AccessTokenProvider {
    suspend fun accessToken(): String?
}
