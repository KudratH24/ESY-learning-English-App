package com.example.esy_learnenglishsmarter.features.learning.domain.model

/**
 * Hierarchy for external resource references.
 * Ensures the app can handle various media types uniformly.
 */
sealed interface ResourceReference {
    val id: String
    val url: String
    val metadata: Map<String, String>

    data class Audio(
        override val id: String,
        override val url: String,
        val durationMillis: Long? = null,
        val format: String? = null,
        override val metadata: Map<String, String> = emptyMap()
    ) : ResourceReference

    data class Image(
        override val id: String,
        override val url: String,
        val altText: LocalizedId? = null,
        override val metadata: Map<String, String> = emptyMap()
    ) : ResourceReference

    data class Video(
        override val id: String,
        override val url: String,
        val thumbnail: Image? = null,
        override val metadata: Map<String, String> = emptyMap()
    ) : ResourceReference

    data class Animation(
        override val id: String,
        override val url: String, // e.g., Lottie JSON URL
        override val metadata: Map<String, String> = emptyMap()
    ) : ResourceReference

    data class Document(
        override val id: String,
        override val url: String,
        val fileType: String,
        override val metadata: Map<String, String> = emptyMap()
    ) : ResourceReference

    data class Icon(
        override val id: String,
        override val url: String, // vector path or image resource name
        override val metadata: Map<String, String> = emptyMap()
    ) : ResourceReference
}
