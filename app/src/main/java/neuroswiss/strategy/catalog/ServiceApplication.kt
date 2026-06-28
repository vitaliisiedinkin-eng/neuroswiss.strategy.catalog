package neuroswiss.strategy.catalog

import android.app.Application
import neuroswiss.strategy.catalog.di.dataModule
import neuroswiss.strategy.catalog.di.dispatcherModule
import neuroswiss.strategy.catalog.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class ServiceApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@ServiceApplication)
            modules(appModules)
        }
    }
}