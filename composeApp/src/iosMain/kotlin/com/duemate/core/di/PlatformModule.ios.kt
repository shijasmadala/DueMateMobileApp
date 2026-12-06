package com.duemate.core.di

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.duemate.core.datastore.PREFERENCES_FILE_NAME
import com.duemate.core.network.ApiConfig
import com.duemate.core.network.IosApiConfig
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import kotlinx.cinterop.ExperimentalForeignApi
import okio.Path.Companion.toPath
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

actual val platformModule: Module = module {
    single<ApiConfig> { IosApiConfig() }
    single<HttpClientEngine> { Darwin.create() }
    single {
        PreferenceDataStoreFactory.createWithPath(
            produceFile = { documentsFile(PREFERENCES_FILE_NAME) },
        )
    }
}

@OptIn(ExperimentalForeignApi::class)
private fun documentsFile(fileName: String) = buildString {
    val directory = NSFileManager.defaultManager.URLForDirectory(
        directory = NSDocumentDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = true,
        error = null,
    )
    append(requireNotNull(directory?.path) { "Documents directory is unavailable" })
    append("/")
    append(fileName)
}.toPath()
