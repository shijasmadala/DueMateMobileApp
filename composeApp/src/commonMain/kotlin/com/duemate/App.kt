package com.duemate

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.duemate.presentation.navigation.DueMateNavHost
import com.duemate.presentation.theme.DueMateColors
import com.duemate.presentation.theme.DueMateTheme

@Composable
fun App() {
    DueMateTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = DueMateColors.background,
        ) {
            DueMateNavHost()
        }
    }
}
