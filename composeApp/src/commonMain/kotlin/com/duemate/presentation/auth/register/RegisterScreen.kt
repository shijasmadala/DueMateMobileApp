package com.duemate.presentation.auth.register

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.duemate.presentation.components.DueMateButton
import com.duemate.presentation.components.DueMateErrorText
import com.duemate.presentation.components.DueMateTextField
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RegisterScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    viewModel: RegisterViewModel = koinViewModel(),
) {
    val state = viewModel.uiState.collectAsStateWithLifecycle().value

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                RegisterEffect.NavigateToDashboard -> onNavigateToDashboard()
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "Create account",
            style = MaterialTheme.typography.headlineMedium,
        )
        DueMateTextField(
            value = state.displayName,
            onValueChange = { viewModel.onEvent(RegisterEvent.DisplayNameChanged(it)) },
            label = "Name",
            enabled = !state.isLoading,
        )
        DueMateTextField(
            value = state.email,
            onValueChange = { viewModel.onEvent(RegisterEvent.EmailChanged(it)) },
            label = "Email",
            enabled = !state.isLoading,
        )
        DueMateTextField(
            value = state.password,
            onValueChange = { viewModel.onEvent(RegisterEvent.PasswordChanged(it)) },
            label = "Password",
            isPassword = true,
            enabled = !state.isLoading,
        )
        DueMateErrorText(state.errorMessage)
        DueMateButton(
            text = "Register",
            isLoading = state.isLoading,
            onClick = { viewModel.onEvent(RegisterEvent.Submit) },
        )
        TextButton(onClick = onNavigateToLogin, enabled = !state.isLoading) {
            Text("Already have an account? Log in")
        }
    }
}
