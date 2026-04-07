package com.alarm.demo.app

import android.app.Application
import com.alarm.demo.di.dbModule
import com.alarm.demo.di.repoModule
import com.alarm.demo.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@App)
            modules(
                dbModule(),
                repoModule(),
                viewModelModule(),
            )
        }
    }
}