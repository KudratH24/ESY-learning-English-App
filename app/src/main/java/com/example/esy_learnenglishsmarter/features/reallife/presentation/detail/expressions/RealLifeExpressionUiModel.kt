package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.expressions

import androidx.compose.ui.graphics.vector.ImageVector
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioExpression

data class ExpressionItemUiModel(
    val id: String,
    val expressionEn: String,
    val expressionNative: String,
    val intentEn: String,
    val intentNative: String,
    val contextNote: String,
    val politenessLevel: String,
    val toneVisual: ToneVisual,
    val toneLabelNative: String,
    val categoryKey: String,
    val categoryTitleEn: String,
    val categoryTitleNative: String,
    val intentIcon: ImageVector,
    val intentEmoji: String,
    val isDiscovered: Boolean = false
) {
    val hasNativeExpression: Boolean get() = expressionNative.isNotBlank() && !expressionNative.equals(expressionEn, ignoreCase = true)
    val hasNativeIntent: Boolean get() = intentNative.isNotBlank() && !intentNative.equals(intentEn, ignoreCase = true)
    val hasNativeTone: Boolean get() = toneLabelNative.isNotBlank() && !toneLabelNative.equals(politenessLevel, ignoreCase = true)
}

data class ExpressionCategoryTabUiModel(
    val key: String,
    val titleEn: String,
    val titleNative: String = "",
    val count: Int,
    val emoji: String
) {
    val hasNativeTitle: Boolean get() = titleNative.isNotBlank() && !titleNative.equals(titleEn, ignoreCase = true)
}

data class RealLifeExpressionUiModel(
    val scenarioId: String,
    val heroTitleEn: String,
    val heroTitleNative: String,
    val heroSubtitleEn: String,
    val heroSubtitleNative: String,
    val scenarioLocation: String,
    val totalCount: Int,
    val discoveredCount: Int,
    val categories: List<ExpressionCategoryTabUiModel>,
    val expressions: List<ExpressionItemUiModel>,
    val visualConfig: ExpressionVisualConfig,
    val nativeLanguageCode: String = "bn"
) {
    val hasNativeHeroTitle: Boolean get() = heroTitleNative.isNotBlank() && !heroTitleNative.equals(heroTitleEn, ignoreCase = true)
    val hasNativeHeroSubtitle: Boolean get() = heroSubtitleNative.isNotBlank() && !heroSubtitleNative.equals(heroSubtitleEn, ignoreCase = true)
    val isSearchRecommended: Boolean get() = totalCount >= 10

    companion object {
        fun from(
            scenario: RealLifeScenarioDomain,
            nativeLanguageCode: String = "bn",
            discoveredIds: Set<String> = emptySet()
        ): RealLifeExpressionUiModel {
            val content = scenario.content
            val intro = content.situationIntro
            val rawExpressions = content.usefulExpressions

            val visualConfig = ExpressionVisualConfig.resolve(
                iconName = scenario.iconName,
                category = scenario.category,
                location = intro.location
            )

            val (heroTitleEn, heroTitleNative) = ExpressionLocalizationResolver.resolveHeroTitle(nativeLanguageCode)
            val (heroSubtitleEn, heroSubtitleNative) = ExpressionLocalizationResolver.resolveHeroSubtitle(scenario, nativeLanguageCode)

            // Map individual expressions
            val mappedItems = rawExpressions.mapIndexed { index, item ->
                val categoryKey = ExpressionLocalizationResolver.deriveCategory(item.expression, item.contextNote)
                val categoryTitleEn = categoryKey
                val categoryTitleNative = ExpressionLocalizationResolver.resolveCategoryTitle(categoryKey, nativeLanguageCode)
                val (intentIcon, intentEmoji) = ExpressionVisualConfig.resolveIntentVisual(item.expression, item.contextNote)
                val toneVisual = ExpressionVisualConfig.resolveTone(item.politenessLevel)
                val toneLabelNative = ExpressionLocalizationResolver.resolveToneLabelNative(item.politenessLevel, nativeLanguageCode)
                val (intentEn, intentNative) = ExpressionLocalizationResolver.deriveIntention(
                    item.expression,
                    item.contextNote,
                    nativeLanguageCode
                )
                val expressionNative = ExpressionLocalizationResolver.resolveExpressionNative(item, nativeLanguageCode)

                val id = item.id.ifEmpty { "expr_$index" }

                ExpressionItemUiModel(
                    id = id,
                    expressionEn = item.expression,
                    expressionNative = expressionNative,
                    intentEn = intentEn,
                    intentNative = intentNative,
                    contextNote = item.contextNote,
                    politenessLevel = item.politenessLevel,
                    toneVisual = toneVisual,
                    toneLabelNative = toneLabelNative,
                    categoryKey = categoryKey,
                    categoryTitleEn = categoryTitleEn,
                    categoryTitleNative = categoryTitleNative,
                    intentIcon = intentIcon,
                    intentEmoji = intentEmoji,
                    isDiscovered = discoveredIds.contains(id)
                )
            }

            // Derive semantic category tabs
            val categoryGroups = mappedItems.groupBy { it.categoryKey }
            val categoryTabs = mutableListOf<ExpressionCategoryTabUiModel>()

            // "All" tab first
            val allTitleNative = ExpressionLocalizationResolver.resolveCategoryTitle("All", nativeLanguageCode)
            categoryTabs.add(
                ExpressionCategoryTabUiModel(
                    key = "ALL",
                    titleEn = "All Expressions",
                    titleNative = allTitleNative,
                    count = mappedItems.size,
                    emoji = "💬"
                )
            )

            // Specific category tabs
            categoryGroups.forEach { (catKey, itemsInCat) ->
                val tabEmoji = when {
                    catKey.contains("Arrival") || catKey.contains("Seating") -> "🪑"
                    catKey.contains("Order") || catKey.contains("Suggestion") -> "🍽️"
                    catKey.contains("Request") || catKey.contains("Preference") -> "✨"
                    catKey.contains("Bill") || catKey.contains("Payment") -> "💳"
                    else -> "🤝"
                }
                val catNative = ExpressionLocalizationResolver.resolveCategoryTitle(catKey, nativeLanguageCode)
                categoryTabs.add(
                    ExpressionCategoryTabUiModel(
                        key = catKey,
                        titleEn = catKey,
                        titleNative = catNative,
                        count = itemsInCat.size,
                        emoji = tabEmoji
                    )
                )
            }

            val discoveredCount = mappedItems.count { it.isDiscovered }

            return RealLifeExpressionUiModel(
                scenarioId = scenario.id,
                heroTitleEn = heroTitleEn,
                heroTitleNative = heroTitleNative,
                heroSubtitleEn = heroSubtitleEn,
                heroSubtitleNative = heroSubtitleNative,
                scenarioLocation = intro.location.ifEmpty { scenario.title },
                totalCount = mappedItems.size,
                discoveredCount = discoveredCount,
                categories = categoryTabs,
                expressions = mappedItems,
                visualConfig = visualConfig,
                nativeLanguageCode = nativeLanguageCode
            )
        }
    }
}
