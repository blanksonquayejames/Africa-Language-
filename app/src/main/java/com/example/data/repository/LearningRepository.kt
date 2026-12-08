package com.example.data.repository

import android.content.Context
import com.example.data.audio.AfriAudioEngine
import com.example.data.catalog.AfricanCountriesCatalog
import com.example.data.catalog.AfricanLanguagesCatalog
import com.example.data.catalog.CurriculumCatalog
import com.example.data.local.AfriLingoDatabase
import com.example.data.local.DownloadedModuleEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.SavedPhraseEntity
import com.example.data.local.SyncQueueEntity
import com.example.data.local.UserPreferencesRepository
import com.example.data.local.UserPrefsState
import com.example.data.remote.PhpBackendApi
import com.example.data.remote.SyncBatchRequest
import com.example.data.remote.SyncProgressPayload
import com.example.domain.model.AfricanCountry
import com.example.domain.model.AfricanLanguage
import com.example.domain.model.CurriculumModule
import com.example.domain.model.PhraseItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class LearningRepository(context: Context) {
    private val db = AfriLingoDatabase.getInstance(context)
    private val progressDao = db.lessonProgressDao()
    private val downloadedDao = db.downloadedModuleDao()
    private val savedPhraseDao = db.savedPhraseDao()
    private val syncQueueDao = db.syncQueueDao()

    val prefsRepo = UserPreferencesRepository(context)
    val audioEngine = AfriAudioEngine(context)

    val countries: List<AfricanCountry> = AfricanCountriesCatalog.allCountries
    val languages: List<AfricanLanguage> = AfricanLanguagesCatalog.allLanguages

    val allProgress: Flow<List<LessonProgressEntity>> = progressDao.observeAllProgress()
    val downloadedModules: Flow<List<DownloadedModuleEntity>> = downloadedDao.observeDownloadedModules()
    val savedPhrases: Flow<List<SavedPhraseEntity>> = savedPhraseDao.observeSavedPhrases()
    val syncQueue: Flow<List<SyncQueueEntity>> = syncQueueDao.observeSyncQueue()
    val userPrefs: Flow<UserPrefsState> = prefsRepo.userPrefs

    fun getModulesForLanguage(languageId: String): List<CurriculumModule> =
        CurriculumCatalog.getModulesForLanguage(languageId)

    suspend fun recordLessonCompleted(
        lessonId: String,
        languageId: String,
        moduleId: String,
        xpEarned: Int,
        accuracyPercent: Int
    ) {
        val now = System.currentTimeMillis()
        progressDao.upsertProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                languageId = languageId,
                moduleId = moduleId,
                completedAtMillis = now,
                xpEarned = xpEarned,
                accuracyPercent = accuracyPercent,
                syncPending = true
            )
        )
        prefsRepo.addXp(xpEarned)

        val payload = """{"lessonId":"$lessonId","languageId":"$languageId","xp":$xpEarned,"accuracy":$accuracyPercent}"""
        syncQueueDao.enqueueEvent(
            SyncQueueEntity(
                eventType = "LESSON_COMPLETED",
                payloadJson = payload,
                createdAtMillis = now,
                synced = false
            )
        )
    }

    suspend fun downloadModuleForOffline(module: CurriculumModule): DownloadedModuleEntity =
        withContext(Dispatchers.IO) {
            val phrases = CurriculumCatalog.getPhrasesForModule(module.id)
            var totalBytes = 0L
            phrases.forEach { phrase ->
                val cachedFile = audioEngine.ensurePhraseCached(phrase)
                totalBytes += cachedFile.length()
            }
            val entity = DownloadedModuleEntity(
                moduleId = module.id,
                languageId = module.languageId,
                title = "${AfricanLanguagesCatalog.getLanguageById(module.languageId).name} — ${module.title}",
                audioFilesCount = phrases.size,
                sizeBytes = totalBytes,
                downloadedAtMillis = System.currentTimeMillis()
            )
            downloadedDao.upsertModule(entity)
            entity
        }

    suspend fun removeOfflineModule(moduleId: String) {
        downloadedDao.deleteModule(moduleId)
    }

    suspend fun toggleSavePhrase(phrase: PhraseItem, currentlySaved: Boolean) {
        if (currentlySaved) {
            savedPhraseDao.deletePhrase(phrase.id)
        } else {
            savedPhraseDao.savePhrase(
                SavedPhraseEntity(
                    phraseId = phrase.id,
                    languageId = phrase.languageId,
                    nativeText = phrase.nativeText,
                    phoneticGuide = phrase.phoneticGuide,
                    englishMeaning = phrase.englishMeaning,
                    culturalNote = phrase.culturalNote,
                    audioFileName = phrase.audioFileName,
                    savedAtMillis = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun removeSavedPhrase(phraseId: String) {
        savedPhraseDao.deletePhrase(phraseId)
    }

    suspend fun markCountryExplored(isoCode: String) {
        prefsRepo.markCountryExplored(isoCode)
    }

    suspend fun syncWithPhpServer(serverUrl: String): String = withContext(Dispatchers.IO) {
        val pending = syncQueueDao.getPendingEvents()
        if (serverUrl.isBlank()) {
            val msg = "Queued ${pending.size} local offline event(s). Add a PHP server URL when ready to push."
            prefsRepo.setLastSyncMessage(msg)
            return@withContext msg
        }

        val api = PhpBackendApi.create(serverUrl)
        if (api == null) {
            val msg = "Invalid server URL. Must begin with http:// or https://"
            prefsRepo.setLastSyncMessage(msg)
            return@withContext msg
        }

        return@withContext try {
            val payload = pending.map { event ->
                SyncProgressPayload(
                    lessonId = event.eventType,
                    languageId = "offline_queue",
                    xpEarned = 25,
                    accuracyPercent = 100,
                    completedAtMillis = event.createdAtMillis
                )
            }
            val response = api.syncProgress(SyncBatchRequest(payload))
            if (response.isSuccessful) {
                syncQueueDao.markAllEventsSynced()
                progressDao.markAllSynced()
                val msg = "Synced ${pending.size} event(s) with PHP server."
                prefsRepo.setLastSyncMessage(msg)
                msg
            } else {
                val msg = "Server returned HTTP ${response.code()} — progress safely retained offline."
                prefsRepo.setLastSyncMessage(msg)
                msg
            }
        } catch (e: Exception) {
            val msg = "Offline mode: server unreachable (${e.localizedMessage ?: "network"}). Progress safe locally."
            prefsRepo.setLastSyncMessage(msg)
            msg
        }
    }
}
