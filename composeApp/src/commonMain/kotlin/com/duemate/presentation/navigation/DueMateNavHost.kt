package com.duemate.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.duemate.core.navigation.AppRoute
import com.duemate.presentation.auth.login.LoginScreen
import com.duemate.presentation.auth.register.RegisterScreen
import com.duemate.presentation.dashboard.DashboardScreen
import com.duemate.presentation.landing.LandingScreen
import com.duemate.presentation.splash.SplashScreen

@Composable
fun DueMateNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoute.Splash,
    ) {
        composable<AppRoute.Splash> {
            SplashScreen(
                onNavigateToLanding = {
                    navController.navigate(AppRoute.Landing) {
                        popUpTo(AppRoute.Splash) { inclusive = true }
                    }
                },
                onNavigateToDashboard = {
                    navController.navigate(AppRoute.Dashboard) {
                        popUpTo(AppRoute.Splash) { inclusive = true }
                    }
                },
            )
        }
        composable<AppRoute.Landing> {
            LandingScreen(
                onSignIn = { navController.navigate(AppRoute.Login) },
                onGetStarted = { navController.navigate(AppRoute.Register) },
            )
        }
        composable<AppRoute.Login> {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(AppRoute.Register) },
                onNavigateToDashboard = {
                    navController.navigate(AppRoute.Dashboard) {
                        popUpTo(AppRoute.Login) { inclusive = true }
                    }
                },
            )
        }
        composable<AppRoute.Register> {
            RegisterScreen(
                onNavigateToLogin = { navController.popBackStack() },
                onNavigateToDashboard = {
                    navController.navigate(AppRoute.Dashboard) {
                        popUpTo(AppRoute.Login) { inclusive = true }
                    }
                },
            )
        }
        composable<AppRoute.Dashboard> {
            DashboardScreen(
                onNavigateToLogin = {
                    navController.navigate(AppRoute.Login) {
                        popUpTo(AppRoute.Dashboard) { inclusive = true }
                    }
                },
            )
        }
    }
}
