package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val languageId: String,
    val moduleId: String,
    val completedAtMillis: Long,
    val xpEarned: Int,
    val accuracyPercent: Int,
    val syncPending: Boolean = true
)

@Entity(tableName = "downloaded_modules")
data class DownloadedModuleEntity(
    @PrimaryKey val moduleId: String,
    val languageId: String,
    val title: String,
    val audioFilesCount: Int,
    val sizeBytes: Long,
    val downloadedAtMillis: Long
)

@Entity(tableName = "saved_phrases")
data class SavedPhraseEntity(
    @PrimaryKey val phraseId: String,
    val languageId: String,
    val nativeText: String,
    val phoneticGuide: String,
    val englishMeaning: String,
    val culturalNote: String,
    val audioFileName: String,
    val savedAtMillis: Long
)

@Entity(tableName = "sync_queue")
data class SyncQueueEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val eventType: String,
    val payloadJson: String,
    val createdAtMillis: Long,
    val synced: Boolean = false
)
