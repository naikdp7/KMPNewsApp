import androidx.room.RoomDatabase
import database.room.dto.RoomDb
import database.room.dto.iosDatabaseBuilder
import org.koin.dsl.module

val iosModule = module {
    single<RoomDatabase.Builder<RoomDb>> { iosDatabaseBuilder() }
}