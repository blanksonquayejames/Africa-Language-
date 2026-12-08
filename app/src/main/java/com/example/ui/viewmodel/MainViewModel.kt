package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.audio.AudioPlaybackState
import com.example.data.catalog.AfricanCountriesCatalog
import com.example.data.catalog.AfricanLanguagesCatalog
import com.example.data.catalog.CurriculumCatalog
import com.example.data.local.DownloadedModuleEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.SavedPhraseEntity
import com.example.data.local.SyncQueueEntity
import com.example.data.local.UserPrefsState
import com.example.data.repository.LearningRepository
import com.example.domain.model.AfricaRegion
import com.example.domain.model.AfricanCountry
import com.example.domain.model.AfricanLanguage
import com.example.domain.model.CurriculumModule
import com.example.domain.model.Exercise
import com.example.domain.model.Lesson
import com.example.domain.model.PhraseItem
import com.example.domain.model.ToneLevel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class DiscoveryMode {
    BY_COUNTRY,
    BY_LANGUAGE
}

data class LessonSessionState(
    val lesson: Lesson? = null,
    val language: AfricanLanguage? = null,
    val currentIndex: Int = 0,
    val selectedOption: String? = null,
    val isAnswerChecked: Boolean = false,
    val isAnswerCorrect: Boolean = false,
    val correctCount: Int = 0,
    val isCompleted: Boolean = false,
    val spokenTranscript: String = "",
    val micPermissionDenied: Boolean = false
) {
    val currentExercise: Exercise?
        get() = lesson?.exercises?.getOrNull(currentIndex)
}

data class OfflineStorageStats(
    val cachedAudioFiles: Int = 0,
    val cachedBytes: Long = 0L
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = LearningRepository(application)

    val audioState: StateFlow<AudioPlaybackState> = repository.audioEngine.playbackState

    val userPrefs: StateFlow<UserPrefsState> = repository.userPrefs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPrefsState())

    val lessonProgress: StateFlow<List<LessonProgressEntity>> = repository.allProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val downloadedModules: StateFlow<List<DownloadedModuleEntity>> = repository.downloadedModules
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedPhrases: StateFlow<List<SavedPhraseEntity>> = repository.savedPhrases
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val syncQueue: StateFlow<List<SyncQueueEntity>> = repository.syncQueue
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _discoveryMode = MutableStateFlow(DiscoveryMode.BY_COUNTRY)
    val discoveryMode: StateFlow<DiscoveryMode> = _discoveryMode.asStateFlow()

    private val _selectedRegion = MutableStateFlow(AfricaRegion.ALL)
    val selectedRegion: StateFlow<AfricaRegion> = _selectedRegion.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCountry = MutableStateFlow<AfricanCountry?>(null)
    val selectedCountry: StateFlow<AfricanCountry?> = _selectedCountry.asStateFlow()

    private val _phase1Only = MutableStateFlow(false)
    val phase1Only: StateFlow<Boolean> = _phase1Only.asStateFlow()

    private val _downloadingModuleIds = MutableStateFlow<Set<String>>(emptySet())
    val downloadingModuleIds: StateFlow<Set<String>> = _downloadingModuleIds.asStateFlow()

    private val _offlineStats = MutableStateFlow(refreshAudioStatsSnapshot())
    val offlineStats: StateFlow<OfflineStorageStats> = _offlineStats.asStateFlow()

    private val _isSyncing = MutableStateFlow(false)
    val isSyncing: StateFlow<Boolean> = _isSyncing.asStateFlow()

    private val _lessonSession = MutableStateFlow(LessonSessionState())
    val lessonSession: StateFlow<LessonSessionState> = _lessonSession.asStateFlow()

    val filteredCountries: StateFlow<List<AfricanCountry>> = combine(
        _selectedRegion,
        _searchQuery
    ) { region, query ->
        val base = AfricanCountriesCatalog.getByRegion(region)
        val q = query.trim().lowercase()
        if (q.isEmpty()) base
        else base.filter { country ->
            country.name.lowercase().contains(q) ||
                country.capital.lowercase().contains(q) ||
                country.otherLanguagesSummary.lowercase().contains(q) ||
                country.primaryLanguageIds.any { langId ->
                    AfricanLanguagesCatalog.getLanguageById(langId).name.lowercase().contains(q)
                }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), repository.countries)

    val filteredLanguages: StateFlow<List<AfricanLanguage>> = combine(
        _searchQuery,
        _phase1Only
    ) { query, onlyCore ->
        val q = query.trim().lowercase()
        repository.languages.filter { lang ->
            val matchesCore = !onlyCore || lang.isPhase1Core
            val matchesQuery = q.isEmpty() ||
                lang.name.lowercase().contains(q) ||
                lang.nativeName.lowercase().contains(q) ||
                lang.family.lowercase().contains(q) ||
                lang.primaryCountries.any { it.lowercase().contains(q) }
            matchesCore && matchesQuery
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), repository.languages)

    fun setDiscoveryMode(mode: DiscoveryMode) {
        _discoveryMode.value = mode
    }

    fun setSelectedRegion(region: AfricaRegion) {
        _selectedRegion.value = region
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun togglePhase1Only(onlyCore: Boolean) {
        _phase1Only.value = onlyCore
    }

    fun selectCountry(country: AfricanCountry?) {
        _selectedCountry.value = country
        if (country != null) {
            viewModelScope.launch {
                repository.markCountryExplored(country.isoCode)
            }
        }
    }

    fun getLanguage(languageId: String): AfricanLanguage =
        AfricanLanguagesCatalog.getLanguageById(languageId)

    fun getModulesForLanguage(languageId: String): List<CurriculumModule> =
        repository.getModulesForLanguage(languageId)

    fun getAllModules(): List<CurriculumModule> = CurriculumCatalog.allModules

    fun getFeaturedDailyPhrase(): PhraseItem = CurriculumCatalog.getFeaturedDailyPhrase()

    fun playPhrase(phrase: PhraseItem, slowOverride: Boolean? = null) {
        val useSlow = slowOverride ?: userPrefs.value.slowPlaybackDefault
        viewModelScope.launch {
            repository.audioEngine.playPhrase(phrase, useSlow)
            _offlineStats.value = refreshAudioStatsSnapshot()
        }
    }

    fun playSavedPhrase(saved: SavedPhraseEntity) {
        val phrase = PhraseItem(
            id = saved.phraseId,
            languageId = saved.languageId,
            nativeText = saved.nativeText,
            phoneticGuide = saved.phoneticGuide,
            englishMeaning = saved.englishMeaning,
            literalBreakdown = "",
            culturalNote = saved.culturalNote,
            tonePattern = listOf(ToneLevel.MID, ToneLevel.HIGH, ToneLevel.LOW),
            audioFileName = saved.audioFileName,
            dialectTag = "Saved"
        )
        playPhrase(phrase)
    }

    fun playToneGuide(id: String, tones: List<ToneLevel>, spokenFallback: String) {
        viewModelScope.launch {
            repository.audioEngine.playToneSequence(id, tones, spokenFallback)
            _offlineStats.value = refreshAudioStatsSnapshot()
        }
    }

    fun toggleSlowPlayback(enabled: Boolean) {
        viewModelScope.launch {
            repository.prefsRepo.setSlowPlayback(enabled)
        }
    }

    fun downloadModule(module: CurriculumModule) {
        if (_downloadingModuleIds.value.contains(module.id)) return
        viewModelScope.launch {
            _downloadingModuleIds.value = _downloadingModuleIds.value + module.id
            try {
                repository.downloadModuleForOffline(module)
                _offlineStats.value = refreshAudioStatsSnapshot()
            } finally {
                _downloadingModuleIds.value = _downloadingModuleIds.value - module.id
            }
        }
    }

    fun removeOfflineModule(moduleId: String) {
        viewModelScope.launch {
            repository.removeOfflineModule(moduleId)
        }
    }

    fun clearAudioCache() {
        repository.audioEngine.clearCache()
        _offlineStats.value = refreshAudioStatsSnapshot()
    }

    fun toggleBookmarkPhrase(phrase: PhraseItem, isCurrentlySaved: Boolean) {
        viewModelScope.launch {
            repository.toggleSavePhrase(phrase, isCurrentlySaved)
        }
    }

    fun removeSavedPhrase(phraseId: String) {
        viewModelScope.launch {
            repository.removeSavedPhrase(phraseId)
        }
    }

    fun savePhpServerUrl(url: String) {
        viewModelScope.launch {
            repository.prefsRepo.setPhpServerUrl(url)
        }
    }

    fun syncNow() {
        viewModelScope.launch {
            _isSyncing.value = true
            try {
                repository.syncWithPhpServer(userPrefs.value.phpServerUrl)
            } finally {
                _isSyncing.value = false
            }
        }
    }

    // ==================== LESSON PLAYER SESSION ====================

    fun startLesson(languageId: String, lessonId: String) {
        val lesson = CurriculumCatalog.getLessonById(lessonId)
        val language = AfricanLanguagesCatalog.getLanguageById(languageId)
        _lessonSession.value = LessonSessionState(
            lesson = lesson,
            language = language,
            currentIndex = 0
        )
        lesson?.exercises?.firstOrNull()?.targetPhrase?.let { firstPhrase ->
            playPhrase(firstPhrase)
        }
    }

    fun selectExerciseOption(option: String) {
        val current = _lessonSession.value
        if (current.isAnswerChecked) return
        _lessonSession.value = current.copy(selectedOption = option)
    }

    fun updateSpokenTranscript(transcript: String) {
        _lessonSession.value = _lessonSession.value.copy(spokenTranscript = transcript)
    }

    fun markMicPermissionDenied(denied: Boolean) {
        _lessonSession.value = _lessonSession.value.copy(micPermissionDenied = denied)
    }

    fun checkCurrentAnswer() {
        val current = _lessonSession.value
        val exercise = current.currentExercise ?: return
        val chosen = current.selectedOption ?: return
        val correct = chosen == exercise.correctOption
        _lessonSession.value = current.copy(
            isAnswerChecked = true,
            isAnswerCorrect = correct,
            correctCount = if (correct) current.correctCount + 1 else current.correctCount
        )
    }

    fun markSpeakPracticeCompleted() {
        val current = _lessonSession.value
        if (current.isAnswerChecked) return
        _lessonSession.value = current.copy(
            selectedOption = current.currentExercise?.correctOption,
            isAnswerChecked = true,
            isAnswerCorrect = true,
            correctCount = current.correctCount + 1
        )
    }

    fun advanceExercise() {
        val current = _lessonSession.value
        val lesson = current.lesson ?: return
        val nextIndex = current.currentIndex + 1
        if (nextIndex >= lesson.exercises.size) {
            val total = lesson.exercises.size.coerceAtLeast(1)
            val accuracy = ((current.correctCount * 100) / total).coerceIn(0, 100)
            _lessonSession.value = current.copy(isCompleted = true)
            viewModelScope.launch {
                repository.recordLessonCompleted(
                    lessonId = lesson.id,
                    languageId = lesson.languageId,
                    moduleId = lesson.moduleId,
                    xpEarned = lesson.xpReward,
                    accuracyPercent = accuracy
                )
            }
        } else {
            _lessonSession.value = current.copy(
                currentIndex = nextIndex,
                selectedOption = null,
                isAnswerChecked = false,
                isAnswerCorrect = false,
                spokenTranscript = ""
            )
            lesson.exercises.getOrNull(nextIndex)?.targetPhrase?.let { phrase ->
                playPhrase(phrase)
            }
        }
    }

    private fun refreshAudioStatsSnapshot(): OfflineStorageStats {
        return OfflineStorageStats(
            cachedAudioFiles = repository.audioEngine.getCachedFilesCount(),
            cachedBytes = repository.audioEngine.getTotalCachedBytes()
        )
    }

    override fun onCleared() {
        super.onCleared()
        repository.audioEngine.release()
    }
}
