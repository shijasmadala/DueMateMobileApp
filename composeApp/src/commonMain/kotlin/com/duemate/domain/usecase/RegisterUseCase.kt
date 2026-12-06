package com.duemate.domain.usecase

import com.duemate.core.common.AppError
import com.duemate.core.common.AppResult
import com.duemate.domain.model.RegisterCredentials
import com.duemate.domain.model.UserSession
import com.duemate.domain.repository.AuthRepository

class RegisterUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(credentials: RegisterCredentials): AppResult<UserSession> {
        val email = credentials.email.trim()
        val displayName = credentials.displayName.trim()
        val validationError = when {
            displayName.isBlank() -> AppError.Validation("Enter your name.")
            else -> validateEmail(email) ?: validatePassword(credentials.password)
        }
        if (validationError != null) {
            return AppResult.Failure(validationError)
        }
        return authRepository.register(
            credentials.copy(
                email = email,
                displayName = displayName,
            ),
        )
    }
}
