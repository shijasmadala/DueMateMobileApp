package com.duemate.domain.usecase

import com.duemate.core.common.AppError
import com.duemate.core.common.AppResult
import com.duemate.domain.model.LoginCredentials
import com.duemate.domain.model.UserSession
import com.duemate.domain.repository.AuthRepository

class LoginUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(credentials: LoginCredentials): AppResult<UserSession> {
        val email = credentials.email.trim()
        val password = credentials.password
        val validationError = validateEmail(email) ?: validatePassword(password)
        if (validationError != null) {
            return AppResult.Failure(validationError)
        }
        return authRepository.login(credentials.copy(email = email))
    }
}

internal fun validateEmail(email: String): AppError.Validation? {
    if (email.isBlank() || !email.contains("@") || !email.contains(".")) {
        return AppError.Validation("Enter a valid email.")
    }
    return null
}

internal fun validatePassword(password: String): AppError.Validation? {
    if (password.length < 8) {
        return AppError.Validation("Password must be at least 8 characters.")
    }
    return null
}
