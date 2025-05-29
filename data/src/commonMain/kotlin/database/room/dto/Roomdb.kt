package database.room.dto

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor


@Database(entities = [NewsDTO::class], version = 1, exportSchema = false)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class RoomDb:RoomDatabase(){
    abstract fun newsDAO(): NewsDAO
}


@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object AppDatabaseConstructor:RoomDatabaseConstructor<RoomDb>{
    override fun initialize(): RoomDb
}