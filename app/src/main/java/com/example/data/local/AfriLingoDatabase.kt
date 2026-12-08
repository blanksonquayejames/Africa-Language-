package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LessonProgressEntity::class,
        DownloadedModuleEntity::class,
        SavedPhraseEntity::class,
        SyncQueueEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AfriLingoDatabase : RoomDatabase() {
    abstract fun lessonProgressDao(): LessonProgressDao
    abstract fun downloadedModuleDao(): DownloadedModuleDao
    abstract fun savedPhraseDao(): SavedPhraseDao
    abstract fun syncQueueDao(): SyncQueueDao

    companion object {
        @Volatile
        private var INSTANCE: AfriLingoDatabase? = null

        fun getInstance(context: Context): AfriLingoDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AfriLingoDatabase::class.java,
                    "afrilingo_offline.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
