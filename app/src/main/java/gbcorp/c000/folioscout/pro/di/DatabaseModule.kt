package gbcorp.c000.folioscout.pro.di

import androidx.room.Room
import gbcorp.c000.folioscout.pro.data.database.FLSCTDatabase
import org.koin.dsl.module

private const val DB_NAME = "hjvll_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = FLSCTDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<FLSCTDatabase>().cartItemDao() }

    single { get<FLSCTDatabase>().orderDao() }
}