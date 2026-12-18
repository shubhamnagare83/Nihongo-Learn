package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "offline_packs")
data class OfflinePackEntity(
    @PrimaryKey val packId: String,
    val level: String,
    val title: String,
    val itemCount: Int,
    val downloadedAtMs: Long,
    val payloadSummary: String
)

@Dao
interface OfflinePackDao {
    @Query("SELECT * FROM offline_packs ORDER BY downloadedAtMs DESC")
    fun observePacks(): Flow<List<OfflinePackEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePack(pack: OfflinePackEntity)

    @Query("DELETE FROM offline_packs WHERE packId = :packId")
    suspend fun deletePack(packId: String)
}

@Database(entities = [OfflinePackEntity::class], version = 1, exportSchema = false)
abstract class OfflineDatabase : RoomDatabase() {
    abstract fun offlinePackDao(): OfflinePackDao

    companion object {
        @Volatile
        private var instance: OfflineDatabase? = null

        fun getInstance(context: Context): OfflineDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    OfflineDatabase::class.java,
                    "nihongo_offline_packs.db"
                ).fallbackToDestructiveMigration(dropAllTables = true).build().also { instance = it }
            }
        }
    }
}
