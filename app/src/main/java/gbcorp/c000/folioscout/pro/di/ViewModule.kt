package gbcorp.c000.folioscout.pro.di

import gbcorp.c000.folioscout.pro.ui.viewmodel.AppViewModel
import gbcorp.c000.folioscout.pro.ui.viewmodel.CartViewModel
import gbcorp.c000.folioscout.pro.ui.viewmodel.CheckoutViewModel
import gbcorp.c000.folioscout.pro.ui.viewmodel.FLSCTOnboardingVM
import gbcorp.c000.folioscout.pro.ui.viewmodel.OrderViewModel
import gbcorp.c000.folioscout.pro.ui.viewmodel.ProductDetailsViewModel
import gbcorp.c000.folioscout.pro.ui.viewmodel.ProductViewModel
import gbcorp.c000.folioscout.pro.ui.viewmodel.FLSCTSplashVM
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        FLSCTSplashVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        FLSCTOnboardingVM(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}