import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import database.room.dto.RoomDb
import kotlinx.coroutines.IO

class CreateDatabase(private val builder: RoomDatabase.Builder<RoomDb>) {
    fun getDatabase(): RoomDb {
        return builder.fallbackToDestructiveMigration(
            dropAllTables = true
        ).setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(kotlinx.coroutines.Dispatchers.IO)
            .build()
    }
}