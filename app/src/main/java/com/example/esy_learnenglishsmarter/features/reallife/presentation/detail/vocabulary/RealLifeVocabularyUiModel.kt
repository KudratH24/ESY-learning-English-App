package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary

import androidx.compose.ui.graphics.vector.ImageVector
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioVocabularyItem

data class VocabularyWordUiModel(
    val id: String,
    val word: String,
    val ipa: String,
    val meaningEn: String,
    val meaningNative: String = "",
    val exampleEn: String? = null,
    val exampleNative: String? = null,
    val categoryKey: String,
    val categoryTitleEn: String,
    val categoryTitleNative: String = "",
    val icon: ImageVector,
    val emoji: String,
    val audioUrl: String? = null,
    val isDiscovered: Boolean = false
) {
    val hasIpa: Boolean get() = ipa.isNotBlank()
    val hasNativeMeaning: Boolean get() = meaningNative.isNotBlank() && !meaningNative.equals(meaningEn, ignoreCase = true)
    val hasExample: Boolean get() = !exampleEn.isNullOrBlank()
    val hasNativeExample: Boolean get() = !exampleNative.isNullOrBlank() && !exampleNative.equals(exampleEn, ignoreCase = true)

    /**
     * Finds the index range of this vocabulary word (or its root stem) within the example sentence.
     */
    fun findWordHighlightRange(): IntRange? {
        val ex = exampleEn ?: return null
        val target = word.trim().trimEnd('.', '?', '!', ',', ';', ':')
        val idx = ex.indexOf(target, ignoreCase = true)
        return if (idx >= 0) idx until (idx + target.length) else null
    }
}

data class VocabularyCategoryTabUiModel(
    val key: String,
    val titleEn: String,
    val titleNative: String = "",
    val count: Int,
    val emoji: String
) {
    val hasNativeTitle: Boolean get() = titleNative.isNotBlank() && !titleNative.equals(titleEn, ignoreCase = true)
}

/**
 * Scalable Presentation Model for Section 03 Contextual Vocabulary Playground Engine.
 * Supports datasets from 5 to 500+ words with adaptive batching and categories.
 */
data class RealLifeVocabularyUiModel(
    val scenarioId: String,
    val heroTitleEn: String,
    val heroTitleNative: String,
    val heroSubtitleEn: String,
    val heroSubtitleNative: String,
    val scenarioLocation: String,
    val totalWordCount: Int,
    val discoveredCount: Int,
    val categories: List<VocabularyCategoryTabUiModel>,
    val words: List<VocabularyWordUiModel>,
    val visualConfig: VocabularyVisualConfig,
    val nativeLanguageCode: String = "bn"
) {
    val hasNativeHeroTitle: Boolean get() = heroTitleNative.isNotBlank() && !heroTitleNative.equals(heroTitleEn, ignoreCase = true)
    val hasNativeHeroSubtitle: Boolean get() = heroSubtitleNative.isNotBlank() && !heroSubtitleNative.equals(heroSubtitleEn, ignoreCase = true)
    val isSearchRecommended: Boolean get() = totalWordCount >= 12

    companion object {
        fun from(
            scenario: RealLifeScenarioDomain,
            nativeLanguageCode: String = "bn",
            discoveredWordIds: Set<String> = emptySet()
        ): RealLifeVocabularyUiModel {
            val content = scenario.content
            val intro = content.situationIntro
            val rawVocabList = content.essentialVocabulary

            val visualConfig = VocabularyVisualConfig.resolve(
                iconName = scenario.iconName,
                category = scenario.category,
                location = intro.location
            )

            val (heroTitleEn, heroTitleNative) = VocabularyLocalizationResolver.resolveHeroTitle(nativeLanguageCode)
            val (heroSubtitleEn, heroSubtitleNative) = VocabularyLocalizationResolver.resolveHeroSubtitle(scenario, nativeLanguageCode)

            // Map individual vocabulary items
            val mappedWords = rawVocabList.mapIndexed { index, item ->
                val categoryKey = VocabularyLocalizationResolver.deriveCategory(item.word, item.meaning)
                val categoryTitleEn = categoryKey
                val categoryTitleNative = VocabularyLocalizationResolver.resolveCategoryTitle(categoryKey, nativeLanguageCode)
                val (wordIcon, wordEmoji) = VocabularyVisualConfig.resolveWordVisual(item.word)
                val nativeMeaning = VocabularyLocalizationResolver.resolveMeaningNative(item, nativeLanguageCode)

                val exampleEn = item.exampleSentence.takeIf { it.isNotBlank() }
                val exampleNative = item.translations[nativeLanguageCode]
                    ?: item.translations["bn"]

                VocabularyWordUiModel(
                    id = item.id.ifEmpty { "vocab_$index" },
                    word = item.word,
                    ipa = item.ipa,
                    meaningEn = item.meaning,
                    meaningNative = nativeMeaning,
                    exampleEn = exampleEn,
                    exampleNative = exampleNative,
                    categoryKey = categoryKey,
                    categoryTitleEn = categoryTitleEn,
                    categoryTitleNative = categoryTitleNative,
                    icon = wordIcon,
                    emoji = wordEmoji,
                    audioUrl = item.audioUrl,
                    isDiscovered = discoveredWordIds.contains(item.id.ifEmpty { "vocab_$index" })
                )
            }

            // Derive semantic category tabs
            val categoryGroups = mappedWords.groupBy { it.categoryKey }
            val categoryTabs = mutableListOf<VocabularyCategoryTabUiModel>()

            // "All" tab first
            val allTitleNative = VocabularyLocalizationResolver.resolveCategoryTitle("All", nativeLanguageCode)
            categoryTabs.add(
                VocabularyCategoryTabUiModel(
                    key = "ALL",
                    titleEn = "All Words",
                    titleNative = allTitleNative,
                    count = mappedWords.size,
                    emoji = "✨"
                )
            )

            // Specific category tabs
            categoryGroups.forEach { (catKey, wordsInCat) ->
                val tabEmoji = when {
                    catKey.contains("Place") || catKey.contains("Venue") -> "📍"
                    catKey.contains("Food") || catKey.contains("Dining") -> "🍽️"
                    catKey.contains("Payment") || catKey.contains("Bill") -> "💳"
                    catKey.contains("Travel") || catKey.contains("Transport") -> "✈️"
                    catKey.contains("Medical") || catKey.contains("Health") -> "🩺"
                    else -> "💡"
                }
                val catNative = VocabularyLocalizationResolver.resolveCategoryTitle(catKey, nativeLanguageCode)
                categoryTabs.add(
                    VocabularyCategoryTabUiModel(
                        key = catKey,
                        titleEn = catKey,
                        titleNative = catNative,
                        count = wordsInCat.size,
                        emoji = tabEmoji
                    )
                )
            }

            val discoveredCount = mappedWords.count { it.isDiscovered }

            return RealLifeVocabularyUiModel(
                scenarioId = scenario.id,
                heroTitleEn = heroTitleEn,
                heroTitleNative = heroTitleNative,
                heroSubtitleEn = heroSubtitleEn,
                heroSubtitleNative = heroSubtitleNative,
                scenarioLocation = intro.location.ifEmpty { scenario.title },
                totalWordCount = mappedWords.size,
                discoveredCount = discoveredCount,
                categories = categoryTabs,
                words = mappedWords,
                visualConfig = visualConfig,
                nativeLanguageCode = nativeLanguageCode
            )
        }
    }
}
