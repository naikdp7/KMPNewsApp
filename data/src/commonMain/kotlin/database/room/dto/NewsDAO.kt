package database.room.dto

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NewsDAO{
    @Query("SELECT * FROM news")
    suspend fun getAllNews(): List<NewsDTO>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateBookMark(newsDTO: NewsDTO)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(newsDTO: List<NewsDTO>)

    @Query("SELECT * FROM news WHERE isBookMarked = 1")
    fun getAllBookMarks(): Flow<List<NewsDTO>>
}