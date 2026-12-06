package com.duemate.core.di

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.duemate.core.datastore.PREFERENCES_FILE_NAME
import com.duemate.core.network.AndroidApiConfig
import com.duemate.core.network.ApiConfig
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import okio.Path.Companion.toPath
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module = module {
    single<ApiConfig> { AndroidApiConfig() }
    single<HttpClientEngine> { OkHttp.create() }
    single {
        PreferenceDataStoreFactory.createWithPath(
            produceFile = {
                androidContext()
                    .filesDir
                    .resolve(PREFERENCES_FILE_NAME)
                    .absolutePath
                    .toPath()
            },
        )
    }
}
