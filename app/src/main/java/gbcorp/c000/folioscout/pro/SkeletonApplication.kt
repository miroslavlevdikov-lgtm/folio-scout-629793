package gbcorp.c000.folioscout.pro

import android.app.Application
import gbcorp.c000.folioscout.pro.di.dataModule
import gbcorp.c000.folioscout.pro.di.dispatcherModule
import gbcorp.c000.folioscout.pro.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class FLSCTApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@FLSCTApplication)
            modules(appModules)
        }
    }
}