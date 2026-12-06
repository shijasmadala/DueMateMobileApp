package com.duemate.data.remote

import com.duemate.core.common.AppResult
import com.duemate.core.network.safeApiCall
import com.duemate.data.remote.dto.LoginRequestDto
import com.duemate.data.remote.dto.RegisterRequestDto
import com.duemate.data.remote.dto.TokenResponseDto
import com.duemate.data.remote.dto.UserResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import kotlinx.serialization.json.Json

class AuthApi(
    private val client: HttpClient,
    private val json: Json,
) {
    suspend fun login(request: LoginRequestDto): AppResult<TokenResponseDto> =
        client.safeApiCall(json) {
            post("api/v1/auth/login") {
                setBody(request)
            }
        }

    suspend fun register(request: RegisterRequestDto): AppResult<UserResponseDto> =
        client.safeApiCall(json) {
            post("api/v1/auth/register") {
                setBody(request)
            }
        }
}
