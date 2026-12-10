package com.duemate.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.duemate.presentation.components.DueMateMark
import com.duemate.presentation.theme.DueMateColors
import com.duemate.presentation.theme.DueMateStatusBar
import com.duemate.shared.resources.Res
import com.duemate.shared.resources.app_name
import com.duemate.shared.resources.splash_footer
import com.duemate.shared.resources.splash_tagline
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SplashScreen(
    onNavigateToLanding: () -> Unit,
    onNavigateToDashboard: () -> Unit,
    viewModel: SplashViewModel = koinViewModel(),
) {
    DueMateStatusBar(useLightIcons = true)

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                SplashEffect.NavigateToLanding -> onNavigateToLanding()
                SplashEffect.NavigateToDashboard -> onNavigateToDashboard()
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DueMateColors.splash),
    ) {
        Box(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.safeDrawing)) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            DueMateMark(
                containerColor = DueMateColors.onPrimary,
                iconColor = DueMateColors.primary,
                size = 84.dp,
                cornerRadius = 22.dp,
            )
            Spacer(Modifier.height(22.dp))
            Text(
                text = stringResource(Res.string.app_name),
                color = DueMateColors.onPrimary,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.4).sp,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(Res.string.splash_tagline),
                color = DueMateColors.onPrimary.copy(alpha = 0.82f),
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
            )
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .width(36.dp)
                    .height(2.dp)
                    .background(DueMateColors.onPrimary.copy(alpha = 0.45f)),
            )
            Text(
                text = stringResource(Res.string.splash_footer),
                modifier = Modifier.fillMaxWidth(),
                color = DueMateColors.onPrimary.copy(alpha = 0.78f),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.6.sp,
                textAlign = TextAlign.Center,
            )
        }
        }
    }
}
