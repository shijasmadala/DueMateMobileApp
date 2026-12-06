package com.duemate.core.di

import com.duemate.presentation.auth.login.LoginViewModel
import com.duemate.presentation.auth.register.RegisterViewModel
import com.duemate.presentation.dashboard.DashboardViewModel
import com.duemate.presentation.splash.SplashViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::SplashViewModel)
    viewModelOf(::LoginViewModel)
    viewModelOf(::RegisterViewModel)
    viewModelOf(::DashboardViewModel)
}
