package com.example.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
data object DiscoverRoute

@Serializable
data class LanguageHubRoute(val languageId: String)

@Serializable
data class LessonPlayerRoute(val languageId: String, val lessonId: String)

@Serializable
data object OfflineSyncRoute
