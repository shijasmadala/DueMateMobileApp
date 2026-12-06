package com.duemate.core.di

import com.duemate.domain.usecase.LoginUseCase
import com.duemate.domain.usecase.LogoutUseCase
import com.duemate.domain.usecase.ObserveSessionUseCase
import com.duemate.domain.usecase.RegisterUseCase
import org.koin.dsl.module

val useCaseModule = module {
    single { LoginUseCase(get()) }
    single { RegisterUseCase(get()) }
    single { ObserveSessionUseCase(get()) }
    single { LogoutUseCase(get()) }
}
