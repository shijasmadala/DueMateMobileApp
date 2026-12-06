package com.duemate.data.repository

import com.duemate.core.common.AppResult
import com.duemate.data.local.SessionLocalDataSource
import com.duemate.data.mapper.toDto
import com.duemate.data.mapper.toSession
import com.duemate.data.remote.AuthApi
import com.duemate.domain.model.LoginCredentials
import com.duemate.domain.model.RegisterCredentials
import com.duemate.domain.model.UserSession
import com.duemate.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class AuthRepositoryImpl(
    private val authApi: AuthApi,
    private val sessionLocalDataSource: SessionLocalDataSource,
) : AuthRepository {
    override fun observeSession(): Flow<UserSession?> = sessionLocalDataSource.observeSession()

    override suspend fun login(credentials: LoginCredentials): AppResult<UserSession> {
        return when (val result = authApi.login(credentials.toDto())) {
            is AppResult.Success -> {
                val session = result.data.toSession()
                sessionLocalDataSource.save(session)
                AppResult.Success(session)
            }
            is AppResult.Failure -> result
        }
    }

    override suspend fun register(credentials: RegisterCredentials): AppResult<UserSession> {
        return when (val registered = authApi.register(credentials.toDto())) {
            is AppResult.Failure -> registered
            is AppResult.Success -> login(
                LoginCredentials(
                    email = credentials.email,
                    password = credentials.password,
                ),
            )
        }
    }

    override suspend fun logout() {
        sessionLocalDataSource.clear()
    }
}
