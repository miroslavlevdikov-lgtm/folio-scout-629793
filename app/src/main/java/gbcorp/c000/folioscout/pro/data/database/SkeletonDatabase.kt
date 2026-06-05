package gbcorp.c000.folioscout.pro.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import gbcorp.c000.folioscout.pro.data.dao.CartItemDao
import gbcorp.c000.folioscout.pro.data.dao.OrderDao
import gbcorp.c000.folioscout.pro.data.database.converter.Converters
import gbcorp.c000.folioscout.pro.data.entity.CartItemEntity
import gbcorp.c000.folioscout.pro.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FLSCTDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}