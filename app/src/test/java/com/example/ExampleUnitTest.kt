package com.example

import com.example.data.catalog.AfricanCountriesCatalog
import com.example.data.catalog.AfricanLanguagesCatalog
import com.example.data.catalog.CurriculumCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun catalog_covers_all_54_african_countries_with_valid_languages_and_lessons() {
        val countries = AfricanCountriesCatalog.allCountries
        assertEquals(54, countries.size)
        assertEquals(54, countries.map { it.isoCode }.distinct().size)

        val languageIds = AfricanLanguagesCatalog.allLanguages.map { it.id }.toSet()
        countries.forEach { country ->
            assertTrue("${country.name} must map at least 1 language", country.primaryLanguageIds.isNotEmpty())
            country.primaryLanguageIds.forEach { langId ->
                assertTrue("Unknown language $langId for ${country.name}", langId in languageIds)
            }
        }

        AfricanLanguagesCatalog.allLanguages.forEach { lang ->
            val modules = CurriculumCatalog.getModulesForLanguage(lang.id)
            assertTrue("${lang.name} must have at least 1 curriculum module", modules.isNotEmpty())
            assertTrue("${lang.name} must have exercises", modules.first().lessons.first().exercises.isNotEmpty())
        }
    }
}
