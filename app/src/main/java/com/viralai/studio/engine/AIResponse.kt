package com.viralai.studio.engine

data class AIResponse(
    val title: String,
    val hook: String,
    val script: String,
    val caption: String,
    val hashtags: List<String>,
    val engineName: String,
    val isAiGenerated: Boolean
)
