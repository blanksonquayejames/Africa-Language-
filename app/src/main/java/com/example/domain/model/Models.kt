package com.example.domain.model

enum class AfricaRegion(val displayName: String, val badgeLabel: String) {
    ALL("All 54", "All Regions"),
    WEST("West Africa", "West"),
    EAST("East Africa", "East"),
    CENTRAL("Central Africa", "Central"),
    SOUTHERN("Southern Africa", "Southern"),
    NORTH("North Africa", "North")
}

enum class TtsRoutingProvider(val label: String, val description: String) {
    GHANA_NLP("GhanaNLP Specialized", "Regional TTS & ASR for Ghanaian tonal languages"),
    REGIONAL_CURATED("Regional Tonal Curated", "Native-reviewed tonal & diacritic routing"),
    PAN_AFRICAN_TTS("Pan-African Audio Engine", "Cache-first regional speech synthesis"),
    BASELINE_TTS("Standard Multilingual TTS", "Broad baseline synthesis with native review")
}

enum class ExerciseType(val label: String) {
    LISTEN_MATCH("Listen & Match"),
    TRANSLATE("Translate"),
    SPEAK_PHRASE("Speak & Tone")
}

enum class ToneLevel {
    HIGH, MID, LOW
}

data class ToneGuideItem(
    val symbol: String,
    val title: String,
    val explanation: String,
    val examplePhrase: String,
    val exampleMeaning: String,
    val tones: List<ToneLevel>
)

data class AfricanCountry(
    val isoCode: String,
    val name: String,
    val region: AfricaRegion,
    val capital: String,
    val flagEmoji: String,
    val primaryLanguageIds: List<String>,
    val otherLanguagesSummary: String,
    val linguisticHighlight: String
)

data class AfricanLanguage(
    val id: String,
    val code: String,
    val name: String,
    val nativeName: String,
    val family: String,
    val scriptNote: String,
    val toneSystemNote: String,
    val isPhase1Core: Boolean,
    val routingProvider: TtsRoutingProvider,
    val primaryCountries: List<String>,
    val sampleGreeting: String,
    val sampleTranslation: String,
    val specialCharacters: List<String>,
    val toneGuide: List<ToneGuideItem>,
    val accentHexIndex: Int
)

data class PhraseItem(
    val id: String,
    val languageId: String,
    val nativeText: String,
    val phoneticGuide: String,
    val englishMeaning: String,
    val literalBreakdown: String,
    val culturalNote: String,
    val tonePattern: List<ToneLevel>,
    val audioFileName: String, // e.g., ak_gh_twi_greetings_001.wav
    val dialectTag: String
)

data class Exercise(
    val id: String,
    val type: ExerciseType,
    val prompt: String,
    val targetPhrase: PhraseItem,
    val options: List<String>,
    val correctOption: String,
    val hint: String
)

data class Lesson(
    val id: String,
    val moduleId: String,
    val languageId: String,
    val orderIndex: Int,
    val title: String,
    val subtitle: String,
    val estimatedMinutes: Int,
    val xpReward: Int,
    val exercises: List<Exercise>
)

data class CurriculumModule(
    val id: String,
    val languageId: String,
    val orderIndex: Int,
    val title: String,
    val description: String,
    val topicTag: String,
    val lessons: List<Lesson>
)
