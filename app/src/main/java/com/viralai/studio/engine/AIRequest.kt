package com.viralai.studio.engine

enum class ContentLanguage {
    AR, TR
}

enum class ContentPlatform {
    TIKTOK, YOUTUBE
}

data class AIRequest(
    val idea: String,
    val language: ContentLanguage,
    val platform: ContentPlatform
)
