package com.duemate.presentation.dashboard

import androidx.lifecycle.viewModelScope
import com.duemate.domain.usecase.LogoutUseCase
import com.duemate.domain.usecase.ObserveSessionUseCase
import com.duemate.presentation.components.StatefulViewModel
import kotlinx.coroutines.launch

data class DashboardUiState(
    val userName: String = "",
    val email: String = "",
)

sealed interface DashboardEffect {
    data object NavigateToLogin : DashboardEffect
}

class DashboardViewModel(
    observeSessionUseCase: ObserveSessionUseCase,
    private val logoutUseCase: LogoutUseCase,
) : StatefulViewModel<DashboardUiState, DashboardEffect>(DashboardUiState()) {
    init {
        viewModelScope.launch {
            observeSessionUseCase().collect { session ->
                if (session == null) {
                    sendEffect(DashboardEffect.NavigateToLogin)
                } else {
                    setState {
                        copy(
                            userName = session.userName,
                            email = session.email,
                        )
                    }
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
        }
    }
}
