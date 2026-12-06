package com.duemate.core.di

import com.duemate.core.network.HttpClientFactory
import kotlinx.serialization.json.Json
import org.koin.dsl.module

val networkModule = module {
    single {
        Json {
            ignoreUnknownKeys = true
            isLenient = true
            explicitNulls = false
        }
    }
    single {
        HttpClientFactory(
            engine = get(),
            apiConfig = get(),
            json = get(),
            accessTokenProvider = get(),
        ).create()
    }
}
