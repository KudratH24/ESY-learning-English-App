package com.example.esy_learnenglishsmarter.core.designsystem.typography

/**
 * User-selectable font size scaling options for educational learning content.
 *
 * Scales:
 * - SMALL = 0.90x
 * - STANDARD = 1.00x (Default)
 * - LARGE = 1.15x
 * - EXTRA_LARGE = 1.30x
 */
enum class LearningFontSizeScale(
    val scale: Float,
    val displayName: String,
    val multiplierLabel: String
) {
    SMALL(0.90f, "Small", "0.90x"),
    STANDARD(1.00f, "Standard", "1.00x"),
    LARGE(1.15f, "Large", "1.15x"),
    EXTRA_LARGE(1.30f, "Extra Large", "1.30x");

    companion object {
        val DEFAULT = STANDARD

        fun fromName(name: String?): LearningFontSizeScale {
            return entries.find { it.name.equals(name, ignoreCase = true) } ?: DEFAULT
        }
    }
}
