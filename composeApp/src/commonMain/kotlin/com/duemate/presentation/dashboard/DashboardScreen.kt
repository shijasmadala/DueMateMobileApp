package com.duemate.presentation.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.duemate.presentation.components.DueMateButton
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DashboardScreen(
    onNavigateToLogin: () -> Unit,
    viewModel: DashboardViewModel = koinViewModel(),
) {
    val state = viewModel.uiState.collectAsStateWithLifecycle().value

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                DashboardEffect.NavigateToLogin -> onNavigateToLogin()
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = "Dashboard",
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            text = if (state.userName.isBlank()) "Signed in" else "Hello, ${state.userName}",
            style = MaterialTheme.typography.titleLarge,
        )
        if (state.email.isNotBlank()) {
            Text(
                text = state.email,
                style = MaterialTheme.typography.bodyLarge,
            )
        }
        Text(
            text = "Subscriptions, bills, and documents will live here.",
            style = MaterialTheme.typography.bodyMedium,
        )
        DueMateButton(
            text = "Log out",
            onClick = viewModel::logout,
        )
    }
}
