package com.viralai.studio.engine

class LocalDraftEngine : ViralAIEngine {

    override fun generate(request: AIRequest): AIResponse {

        val validation = PrivacyGuard.validate(request)

        require(validation.valid) {
            validation.reason ?: "Invalid request"
        }

        val idea = request.idea.trim()

        val isArabic = request.language == ContentLanguage.AR
        val isTikTok = request.platform == ContentPlatform.TIKTOK

        val title = if (isArabic) {
            if (isTikTok) "اكتشف الحقيقة المدهشة حول $idea"
            else "دليل شامل: كل ما تحتاج معرفته عن $idea"
        } else {
            if (isTikTok) "$idea hakkında şaşırtıcı gerçek"
            else "$idea hakkında kapsamlı rehber"
        }

        val hook = if (isArabic) {
            if (isTikTok) "هل تعرف ما الذي يجعل $idea مثيراً للاهتمام؟"
            else "في هذا الفيديو سنتعرف بالتفصيل على $idea."
        } else {
            if (isTikTok) "$idea hakkında ilginç bir gerçeği biliyor musun?"
            else "Bu videoda $idea konusunu ayrıntılı olarak inceleyeceğiz."
        }

        val script = if (isArabic) {
            "المشهد الأول: افتح بسؤال يجذب الانتباه حول $idea.\n\n" +
            "المشهد الثاني: اشرح الفكرة بمعلومات واضحة ومشاهد مناسبة.\n\n" +
            "المشهد الثالث: اختم بخلاصة وسؤال للجمهور.\n\n" +
            "تنبيه: تحقق من المعلومات وأضف مصادر موثوقة."
        } else {
            "Sahne 1: $idea hakkında dikkat çekici bir soruyla başla.\n\n" +
            "Sahne 2: Konuyu açık bilgiler ve uygun görüntülerle anlat.\n\n" +
            "Sahne 3: Bir özet ve izleyiciye yönelik soruyla bitir.\n\n" +
            "Not: Bilgileri doğrula ve güvenilir kaynaklar ekle."
        }

        val caption = if (isArabic) {
            "اكتشف المزيد عن $idea. ما رأيك؟"
        } else {
            "$idea hakkında daha fazlasını keşfet. Sen ne düşünüyorsun?"
        }

        val hashtags = if (isArabic) {
            listOf("#معلومات", "#تعلم", "#حقائق", "#محتوى")
        } else {
            listOf("#bilgi", "#öğren", "#gerçekler", "#video")
        }

        return AIResponse(
            title = title,
            hook = hook,
            script = script,
            caption = caption,
            hashtags = hashtags,
            engineName = "Viral AI Local Draft Engine",
            isAiGenerated = false
        )
    }
}
