package com.duemate

import androidx.compose.ui.window.ComposeUIViewController
import com.duemate.core.di.initKoin
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController {
    initKoin()
    return ComposeUIViewController { App() }
}
