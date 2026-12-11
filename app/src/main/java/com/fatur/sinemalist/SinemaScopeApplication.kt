package com.fatur.sinemalist

import android.app.Application
import com.fatur.sinemalist.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.dsl.module

class SinemaScopeApplication:Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin{
            androidContext(this@SinemaScopeApplication)
            modules(appModule)
        }
    }
}