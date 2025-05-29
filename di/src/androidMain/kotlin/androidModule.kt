import androidx.room.RoomDatabase
import database.room.dto.RoomDb
import database.room.dto.androidDataBaseBuilder
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidModule = module {
    single<RoomDatabase.Builder<RoomDb>>{ androidDataBaseBuilder(androidContext()) }
}