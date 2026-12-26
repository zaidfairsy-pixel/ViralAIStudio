package com.viralai.studio.engine

data class PrivacyValidation(
    val valid: Boolean,
    val reason: String? = null
)

object PrivacyGuard {

    private const val MAX_IDEA_LENGTH = 2000

    fun validate(request: AIRequest): PrivacyValidation {
        val idea = request.idea

        if (idea.isBlank()) {
            return PrivacyValidation(false, "Idea is empty")
        }

        if (idea.length > MAX_IDEA_LENGTH) {
            return PrivacyValidation(false, "Idea is too long")
        }

        if (idea.any {
            it.isISOControl() &&
            it != '\n' &&
            it != '\r' &&
            it != '\t'
        }) {
            return PrivacyValidation(false, "Invalid control characters")
        }

        return PrivacyValidation(true)
    }
}
