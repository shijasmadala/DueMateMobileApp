package com.duemate.core.network

import io.ktor.client.plugins.logging.LogLevel
import kotlin.experimental.ExperimentalNativeApi
import kotlin.native.Platform

@OptIn(ExperimentalNativeApi::class)
internal actual val networkLogLevel: LogLevel =
    if (Platform.isDebugBinary) LogLevel.INFO else LogLevel.NONE
