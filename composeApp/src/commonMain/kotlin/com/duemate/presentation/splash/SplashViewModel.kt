package com.duemate.presentation.splash

import androidx.lifecycle.viewModelScope
import com.duemate.domain.usecase.ObserveSessionUseCase
import com.duemate.presentation.components.StatefulViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

data class SplashUiState(
    val isCheckingSession: Boolean = true,
)

sealed interface SplashEffect {
    data object NavigateToLanding : SplashEffect

    data object NavigateToDashboard : SplashEffect
}

class SplashViewModel(
    private val observeSessionUseCase: ObserveSessionUseCase,
) : StatefulViewModel<SplashUiState, SplashEffect>(SplashUiState()) {
    init {
        viewModelScope.launch {
            val session = async { observeSessionUseCase().first() }
            delay(SPLASH_HOLD_MILLIS)
            setState { copy(isCheckingSession = false) }
            sendEffect(
                if (session.await() == null) {
                    SplashEffect.NavigateToLanding
                } else {
                    SplashEffect.NavigateToDashboard
                },
            )
        }
    }

    private companion object {
        const val SPLASH_HOLD_MILLIS = 1_100L
    }
}
