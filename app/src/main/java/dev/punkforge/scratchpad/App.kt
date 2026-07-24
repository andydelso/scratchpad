package dev.punkforge.scratchpad

import android.app.Application
import dev.punkforge.scratchpad.screens.graphs.graphsModule
import dev.punkforge.scratchpad.screens.home.homeModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(
                appModule,
                homeModule,
                graphsModule
            )
        }
    }
}
