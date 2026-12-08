package com.example.data.catalog

import com.example.domain.model.CurriculumModule
import com.example.domain.model.Lesson
import com.example.domain.model.PhraseItem

object CurriculumCatalog {
    val allModules: List<CurriculumModule> by lazy {
        CurriculumCatalogCore.buildCoreModules() + CurriculumCatalogRegional.buildRegionalModules()
    }

    fun getModulesForLanguage(languageId: String): List<CurriculumModule> {
        return allModules.filter { it.languageId == languageId }.sortedBy { it.orderIndex }
    }

    fun getModuleById(moduleId: String): CurriculumModule? {
        return allModules.firstOrNull { it.id == moduleId }
    }

    fun getLessonById(lessonId: String): Lesson? {
        return allModules.asSequence()
            .flatMap { it.lessons.asSequence() }
            .firstOrNull { it.id == lessonId }
    }

    fun getPhrasesForModule(moduleId: String): List<PhraseItem> {
        return getModuleById(moduleId)?.lessons?.flatMap { lesson ->
            lesson.exercises.map { it.targetPhrase }.distinctBy { it.id }
        }.orEmpty()
    }

    fun getFeaturedDailyPhrase(): PhraseItem {
        return allModules
            .flatMap { it.lessons }
            .flatMap { it.exercises }
            .first { it.targetPhrase.id == "phr_ak_001" }
            .targetPhrase
    }
}
