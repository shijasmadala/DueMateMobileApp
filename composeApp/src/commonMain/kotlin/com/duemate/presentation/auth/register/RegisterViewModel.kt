package com.duemate.presentation.auth.register

import androidx.lifecycle.viewModelScope
import com.duemate.core.common.AppResult
import com.duemate.core.utils.AppTime
import com.duemate.domain.model.RegisterCredentials
import com.duemate.domain.usecase.RegisterUseCase
import com.duemate.presentation.components.StatefulViewModel
import kotlinx.coroutines.launch

data class RegisterUiState(
    val displayName: String = "",
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

sealed interface RegisterEvent {
    data class DisplayNameChanged(val value: String) : RegisterEvent

    data class EmailChanged(val value: String) : RegisterEvent

    data class PasswordChanged(val value: String) : RegisterEvent

    data object Submit : RegisterEvent
}

sealed interface RegisterEffect {
    data object NavigateToDashboard : RegisterEffect
}

class RegisterViewModel(
    private val registerUseCase: RegisterUseCase,
) : StatefulViewModel<RegisterUiState, RegisterEffect>(RegisterUiState()) {
    fun onEvent(event: RegisterEvent) {
        when (event) {
            is RegisterEvent.DisplayNameChanged -> setState {
                copy(displayName = event.value, errorMessage = null)
            }
            is RegisterEvent.EmailChanged -> setState { copy(email = event.value, errorMessage = null) }
            is RegisterEvent.PasswordChanged -> setState { copy(password = event.value, errorMessage = null) }
            RegisterEvent.Submit -> submit()
        }
    }

    private fun submit() {
        val snapshot = uiState.value
        viewModelScope.launch {
            setState { copy(isLoading = true, errorMessage = null) }
            when (
                val result = registerUseCase(
                    RegisterCredentials(
                        email = snapshot.email,
                        password = snapshot.password,
                        displayName = snapshot.displayName,
                        timezone = AppTime.currentTimeZoneId(),
                    ),
                )
            ) {
                is AppResult.Success -> {
                    setState { copy(isLoading = false) }
                    sendEffect(RegisterEffect.NavigateToDashboard)
                }
                is AppResult.Failure -> setState {
                    copy(isLoading = false, errorMessage = result.error.message)
                }
            }
        }
    }
}
