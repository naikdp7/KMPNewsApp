package database.room.dto

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

fun androidDataBaseBuilder(context: Context): RoomDatabase.Builder<RoomDb>{
    val dbFile=context.applicationContext.getDatabasePath("newsDB.db")
    return Room.databaseBuilder(
        context,
        dbFile.absolutePath
    )
}