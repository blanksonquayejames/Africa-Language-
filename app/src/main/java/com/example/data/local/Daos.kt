package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonProgressDao {
    @Query("SELECT * FROM lesson_progress ORDER BY completedAtMillis DESC")
    fun observeAllProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE languageId = :languageId")
    fun observeProgressForLanguage(languageId: String): Flow<List<LessonProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: LessonProgressEntity)

    @Query("UPDATE lesson_progress SET syncPending = 0 WHERE syncPending = 1")
    suspend fun markAllSynced()
}

@Dao
interface DownloadedModuleDao {
    @Query("SELECT * FROM downloaded_modules ORDER BY downloadedAtMillis DESC")
    fun observeDownloadedModules(): Flow<List<DownloadedModuleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertModule(module: DownloadedModuleEntity)

    @Query("DELETE FROM downloaded_modules WHERE moduleId = :moduleId")
    suspend fun deleteModule(moduleId: String)
}

@Dao
interface SavedPhraseDao {
    @Query("SELECT * FROM saved_phrases ORDER BY savedAtMillis DESC")
    fun observeSavedPhrases(): Flow<List<SavedPhraseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePhrase(phrase: SavedPhraseEntity)

    @Query("DELETE FROM saved_phrases WHERE phraseId = :phraseId")
    suspend fun deletePhrase(phraseId: String)
}

@Dao
interface SyncQueueDao {
    @Query("SELECT * FROM sync_queue ORDER BY createdAtMillis DESC")
    fun observeSyncQueue(): Flow<List<SyncQueueEntity>>

    @Query("SELECT * FROM sync_queue WHERE synced = 0")
    suspend fun getPendingEvents(): List<SyncQueueEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun enqueueEvent(event: SyncQueueEntity)

    @Query("UPDATE sync_queue SET synced = 1 WHERE synced = 0")
    suspend fun markAllEventsSynced()

    @Query("DELETE FROM sync_queue WHERE synced = 1")
    suspend fun clearSyncedEvents()
}
