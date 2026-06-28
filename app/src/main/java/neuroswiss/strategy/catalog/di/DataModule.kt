package neuroswiss.strategy.catalog.di

import neuroswiss.strategy.catalog.data.repository.BookingRepository
import neuroswiss.strategy.catalog.data.repository.SVQEFOnboardingRepo
import neuroswiss.strategy.catalog.data.repository.ServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        SVQEFOnboardingRepo(
            svqefOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ServiceRepository() }

    single{
        BookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}