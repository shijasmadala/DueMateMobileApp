package com.duemate.presentation.auth.login

import androidx.lifecycle.viewModelScope
import com.duemate.core.common.AppResult
import com.duemate.domain.model.LoginCredentials
import com.duemate.domain.usecase.LoginUseCase
import com.duemate.presentation.components.StatefulViewModel
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

sealed interface LoginEvent {
    data class EmailChanged(val value: String) : LoginEvent

    data class PasswordChanged(val value: String) : LoginEvent

    data object Submit : LoginEvent
}

sealed interface LoginEffect {
    data object NavigateToDashboard : LoginEffect
}

class LoginViewModel(
    private val loginUseCase: LoginUseCase,
) : StatefulViewModel<LoginUiState, LoginEffect>(LoginUiState()) {
    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.EmailChanged -> setState { copy(email = event.value, errorMessage = null) }
            is LoginEvent.PasswordChanged -> setState { copy(password = event.value, errorMessage = null) }
            LoginEvent.Submit -> submit()
        }
    }

    private fun submit() {
        val snapshot = uiState.value
        viewModelScope.launch {
            setState { copy(isLoading = true, errorMessage = null) }
            when (
                val result = loginUseCase(
                    LoginCredentials(
                        email = snapshot.email,
                        password = snapshot.password,
                    ),
                )
            ) {
                is AppResult.Success -> {
                    setState { copy(isLoading = false) }
                    sendEffect(LoginEffect.NavigateToDashboard)
                }
                is AppResult.Failure -> setState {
                    copy(isLoading = false, errorMessage = result.error.message)
                }
            }
        }
    }
}
