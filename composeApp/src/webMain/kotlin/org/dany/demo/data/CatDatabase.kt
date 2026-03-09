package org.dany.demo.data

import androidx.room3.Database
import androidx.room3.PrimaryKey
import androidx.room3.ConstructedBy
import androidx.room3.Dao
import androidx.room3.Entity
import androidx.room3.Query
import androidx.room3.RoomDatabase
import androidx.room3.RoomDatabaseConstructor
import kotlinx.coroutines.flow.Flow

@Database(entities = [Cat::class], version = 1)
@ConstructedBy(CatDatabaseConstructor::class)
abstract class CatDatabase : RoomDatabase() {
    abstract fun dao(): CatDao
}

@Dao
interface CatDao {

    @Query("INSERT INTO Cat (name) VALUES (:name)")
    suspend fun insertCat(name: String)

    @Query("DELETE FROM Cat")
    suspend fun deleteAllCats()

    @Query("SELECT * FROM Cat")
    fun getCatsFlow(): Flow<List<Cat>>
}

@Entity
data class Cat(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val name: String
)

expect object CatDatabaseConstructor : RoomDatabaseConstructor<CatDatabase> {
    override fun initialize(): CatDatabase
}