package neuroswiss.strategy.catalog.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import neuroswiss.strategy.catalog.data.dao.BookingDao
import neuroswiss.strategy.catalog.data.database.converter.Converters
import neuroswiss.strategy.catalog.data.entity.BookingEntity

@Database(
    entities = [BookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class SVQEFDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

