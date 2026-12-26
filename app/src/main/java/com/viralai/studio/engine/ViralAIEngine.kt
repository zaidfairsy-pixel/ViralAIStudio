package com.viralai.studio.engine

interface ViralAIEngine {

    fun generate(request: AIRequest): AIResponse
}
