package com.duemate.domain.repository

import com.duemate.core.common.AppResult
import com.duemate.domain.model.LoginCredentials
import com.duemate.domain.model.RegisterCredentials
import com.duemate.domain.model.UserSession
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun observeSession(): Flow<UserSession?>

    suspend fun login(credentials: LoginCredentials): AppResult<UserSession>

    suspend fun register(credentials: RegisterCredentials): AppResult<UserSession>

    suspend fun logout()
}
