package com.jij.notiftracker

import android.content.Context
import androidx.room.*

@Entity
data class NotifEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val app: String,
    val title: String,
    val text: String,
    val category: String,
    val time: Long
)

@Dao
interface NotifDao {
    @Query("SELECT * FROM NotifEntity ORDER BY time DESC")
    fun getAll(): kotlinx.coroutines.flow.Flow<List<NotifEntity>>
    @Insert
    fun insert(n: NotifEntity)
    @Query("DELETE FROM NotifEntity")
    fun clearAll()
}

@Database(entities = [NotifEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): NotifDao
    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun get(ctx: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val inst = Room.databaseBuilder(ctx, AppDatabase::class.java, "notifs.db").build()
                INSTANCE = inst
                inst
            }
        }
    }
}
