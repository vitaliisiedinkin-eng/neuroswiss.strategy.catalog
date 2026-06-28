package neuroswiss.strategy.catalog.di

import androidx.room.Room
import neuroswiss.strategy.catalog.data.database.SVQEFDatabase
import org.koin.dsl.module

private const val DB_NAME = "svqef_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = SVQEFDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<SVQEFDatabase>().bookingDao()}

}