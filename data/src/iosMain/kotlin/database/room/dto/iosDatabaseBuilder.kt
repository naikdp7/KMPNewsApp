package database.room.dto

import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

fun iosDatabaseBuilder(): RoomDatabase.Builder<RoomDb>{

    val dbFilePath = documentDirectory() + "/newsDB.db"
    return Room.databaseBuilder(
        dbFilePath,
    )
}

@OptIn(ExperimentalForeignApi::class)
private  fun documentDirectory():String{
    val documentDirectory= NSFileManager.defaultManager.URLForDirectory(
        directory=NSDocumentDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = false,
        error = null,
    )
    return requireNotNull(documentDirectory?.path) {
        "Could not find document directory"
    }
}