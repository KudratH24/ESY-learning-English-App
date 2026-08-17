package com.example.esy_learnenglishsmarter.core.domain.model.step

import kotlinx.serialization.Serializable

@Serializable
data class LessonExample(
    val textEn: String,
    val textBn: String = "",
    val translations: Map<String, String> = emptyMap(),
    val audioUrl: String? = null,
    val audioPhrase: String? = null
) {
    fun getTranslation(languageCode: String = "bn"): String {
        return translations[languageCode]
            ?: if (languageCode == "bn") textBn.ifEmpty { textEn }
            else textEn
    }
}
