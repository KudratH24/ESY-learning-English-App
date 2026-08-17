package com.example.esy_learnenglishsmarter.features.onboarding.domain.model

enum class NativeLanguage(
    val code: String,
    val englishName: String,
    val nativeName: String,
    val flagEmoji: String
) {
    BENGALI("bn", "Bengali", "বাংলা", "🇧🇩"),
    HINDI("hi", "Hindi", "हिंदी", "🇮🇳"),
    SPANISH("es", "Spanish", "Español", "🇪🇸"),
    ARABIC("ar", "Arabic", "العربية", "🇸🇦"),
    FRENCH("fr", "French", "Français", "🇫🇷"),
    GERMAN("de", "German", "Deutsch", "🇩🇪");

    companion object {
        fun fromCode(code: String): NativeLanguage {
            return entries.find { it.code.lowercase() == code.lowercase() } ?: BENGALI
        }
    }
}
