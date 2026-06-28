package neuroswiss.strategy.catalog.di

import neuroswiss.strategy.catalog.data.datastore.SVQEFOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { SVQEFOnboardingPrefs(androidContext()) }
}