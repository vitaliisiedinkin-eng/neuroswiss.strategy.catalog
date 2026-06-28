package neuroswiss.strategy.catalog.di

import neuroswiss.strategy.catalog.ui.viewmodel.BookingViewModel
import neuroswiss.strategy.catalog.ui.viewmodel.CheckoutViewModel
import neuroswiss.strategy.catalog.ui.viewmodel.SVQEFOnboardingVM
import neuroswiss.strategy.catalog.ui.viewmodel.ServiceDetailsViewModel
import neuroswiss.strategy.catalog.ui.viewmodel.ServiceViewModel
import neuroswiss.strategy.catalog.ui.viewmodel.SVQEFSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        SVQEFSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        SVQEFOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ServiceViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        ServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        BookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            bookingRepository = get(),
        )
    }
}