package gbcorp.c000.folioscout.pro.di

import gbcorp.c000.folioscout.pro.data.repository.CartRepository
import gbcorp.c000.folioscout.pro.data.repository.FLSCTOnboardingRepo
import gbcorp.c000.folioscout.pro.data.repository.OrderRepository
import gbcorp.c000.folioscout.pro.data.repository.ProductRepository

import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        FLSCTOnboardingRepo(
            hjvllOnboardingStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { ProductRepository() }

    single {
        CartRepository(
            cartItemDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single {
        OrderRepository(
            orderDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}