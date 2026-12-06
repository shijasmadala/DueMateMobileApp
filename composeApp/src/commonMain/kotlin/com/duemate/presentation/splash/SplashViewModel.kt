package com.duemate.presentation.splash

import androidx.lifecycle.viewModelScope
import com.duemate.domain.usecase.ObserveSessionUseCase
import com.duemate.presentation.components.StatefulViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

data class SplashUiState(
    val isCheckingSession: Boolean = true,
)

sealed interface SplashEffect {
    data object NavigateToLogin : SplashEffect

    data object NavigateToDashboard : SplashEffect
}

class SplashViewModel(
    private val observeSessionUseCase: ObserveSessionUseCase,
) : StatefulViewModel<SplashUiState, SplashEffect>(SplashUiState()) {
    init {
        viewModelScope.launch {
            val session = observeSessionUseCase().first()
            setState { copy(isCheckingSession = false) }
            sendEffect(
                if (session == null) {
                    SplashEffect.NavigateToLogin
                } else {
                    SplashEffect.NavigateToDashboard
                },
            )
        }
    }
}
