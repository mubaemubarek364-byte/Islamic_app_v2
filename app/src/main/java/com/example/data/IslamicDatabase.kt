package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [PrayerLog::class, QuranBookmark::class, Tasbih::class, CachedQuranVerse::class], version = 2, exportSchema = false)
abstract class IslamicDatabase : RoomDatabase() {
    abstract fun dao(): IslamicDao

    companion object {
        @Volatile
        private var INSTANCE: IslamicDatabase? = null

        fun getDatabase(context: Context): IslamicDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    IslamicDatabase::class.java,
                    "islamic_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
