package com.duemate

import android.app.Application
import com.duemate.core.di.initKoin
import org.koin.android.ext.koin.androidContext

class DueMateApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@DueMateApplication)
        }
    }
}
