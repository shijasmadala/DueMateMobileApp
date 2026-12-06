package com.duemate.core.di

import com.duemate.core.network.AccessTokenProvider
import com.duemate.data.local.SessionLocalDataSource
import com.duemate.data.remote.AuthApi
import com.duemate.data.repository.AuthRepositoryImpl
import com.duemate.domain.repository.AuthRepository
import org.koin.dsl.module

val repositoryModule = module {
    single { SessionLocalDataSource(get()) }
    single<AccessTokenProvider> { get<SessionLocalDataSource>() }
    single { AuthApi(get(), get()) }
    single<AuthRepository> { AuthRepositoryImpl(get(), get()) }
}
