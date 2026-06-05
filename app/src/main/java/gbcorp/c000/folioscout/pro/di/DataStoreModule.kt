package gbcorp.c000.folioscout.pro.di

import gbcorp.c000.folioscout.pro.data.datastore.FLSCTOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { FLSCTOnboardingPrefs(androidContext()) }
}