package com.duemate.domain.usecase

import com.duemate.domain.model.UserSession
import com.duemate.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow

class ObserveSessionUseCase(
    private val authRepository: AuthRepository,
) {
    operator fun invoke(): Flow<UserSession?> = authRepository.observeSession()
}
