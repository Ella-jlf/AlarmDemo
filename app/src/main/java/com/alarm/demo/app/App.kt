package com.alarm.demo.app

import android.app.Application
import com.alarm.demo.di.dbModule
import com.alarm.demo.di.repoModule
import com.alarm.demo.di.viewModelModule
import com.yandex.mapkit.MapKitFactory
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        MapKitFactory.setApiKey("e3146047-8ee4-448f-af0f-b735e324d7c1")
        MapKitFactory.initialize(this)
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