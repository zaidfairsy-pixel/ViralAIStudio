package com.viralai.studio

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private enum class AppLanguage { AR, TR }

private data class ContentPlan(
    val title: String,
    val hook: String,
    val script: String,
    val caption: String,
    val hashtags: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("viral_ai_settings", Context.MODE_PRIVATE)
        val saved = prefs.getString("language", "AR") ?: "AR"
        setContent {
            var language by rememberSaveable {
                mutableStateOf(if (saved == "TR") AppLanguage.TR else AppLanguage.AR)
            }
            ViralTheme {
                CompositionLocalProvider(
                    LocalLayoutDirection provides
                        if (language == AppLanguage.AR) LayoutDirection.Rtl else LayoutDirection.Ltr
                ) {
                    Dashboard(
                        language = language,
                        onLanguageChange = {
                            language = it
                            prefs.edit().putString("language", it.name).apply()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun ViralTheme(content: @Composable () -> Unit) {
    val colors = lightColorScheme(
        primary = androidx.compose.ui.graphics.Color(0xFF2457A6),
        secondary = androidx.compose.ui.graphics.Color(0xFF16A085),
        background = androidx.compose.ui.graphics.Color(0xFFF6F8FC),
        surface = androidx.compose.ui.graphics.Color.White
    )
    MaterialTheme(colorScheme = colors, content = content)
}

private fun makePlan(idea: String, language: AppLanguage): ContentPlan {
    val cleanIdea = idea.trim()
    return if (language == AppLanguage.AR) {
        ContentPlan(
            title = "الحقيقة المدهشة حول: $cleanIdea",
            hook = "توقف لحظة! هناك تفصيل لا ينتبه إليه معظم الناس في $cleanIdea...",
            script = "المشهد 1 — افتح بلقطة قوية مرتبطة بـ $cleanIdea، واترك سؤالاً يثير الفضول.\n\n" +
                "المشهد 2 — اشرح الفكرة الأساسية بجمل قصيرة وواضحة، مع عرض تفاصيل بصرية داعمة.\n\n" +
                "المشهد 3 — اكشف المعلومة الأهم أو النتيجة غير المتوقعة، ثم اختم بسؤال يشجع المشاهد على التفكير والتعليق.\n\n" +
                "ملاحظة إنتاجية: أضف مصدراً موثوقاً للتحقق من المعلومات قبل التسجيل والنشر.",
            caption = "هل كنت تعرف هذه التفاصيل عن $cleanIdea؟ شاهد حتى النهاية واكتب رأيك.",
            hashtags = "#معلومات #حقائق #تعلم #محتوى_علمي"
        )
    } else {
        ContentPlan(
            title = "$cleanIdea hakkında şaşırtıcı gerçek",
            hook = "Bir saniye! $cleanIdea hakkında çoğu kişinin fark etmediği bir ayrıntı var...",
            script = "Sahne 1 — $cleanIdea ile ilgili güçlü bir görüntüyle başla ve merak uyandıran bir soru sor.\n\n" +
                "Sahne 2 — Ana fikri kısa ve anlaşılır cümlelerle açıkla; anlatımı destekleyen görüntüler kullan.\n\n" +
                "Sahne 3 — En önemli veya beklenmedik bilgiyi açıkla, ardından izleyiciyi düşünmeye ve yorum yapmaya davet eden bir soruyla bitir.\n\n" +
                "Üretim notu: Seslendirme ve yayından önce bilgileri güvenilir kaynaklardan doğrula.",
            caption = "$cleanIdea hakkında bu ayrıntıları biliyor muydun? Sonuna kadar izle ve fikrini yorumlara yaz.",
            hashtags = "#bilgi #gerçekler #öğren #bilim"
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Dashboard(
    language: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit
) {
    val isAr = language == AppLanguage.AR
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var idea by rememberSaveable { mutableStateOf("") }
    var plan by remember { mutableStateOf<ContentPlan?>(null) }
    val clipboard = LocalClipboardManager.current

    val appTitle = if (isAr) "استوديو الانتشار الذكي" else "Viral AI Studio"
    val subtitle = if (isAr) "من الفكرة إلى محتوى جاهز للنشر" else "Fikirden yayına hazır içeriğe"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(appTitle, fontWeight = FontWeight.Bold, fontSize = 19.sp)
                        Text(subtitle, style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                actions = {
                    TextButton(onClick = {
                        onLanguageChange(if (isAr) AppLanguage.TR else AppLanguage.AR)
                    }) {
                        Icon(Icons.Default.Language, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text(if (isAr) "TR" else "ع")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.AutoAwesome, null) },
                    label = { Text(if (isAr) "الرئيسية" else "Ana sayfa") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Movie, null) },
                    label = { Text(if (isAr) "المحتوى" else "İçerik") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.CalendarMonth, null) },
                    label = { Text(if (isAr) "الجدولة" else "Takvim") }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
                .verticalScroll(rememberScrollState()).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when (selectedTab) {
                0 -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                        shape = RoundedCornerShape(22.dp)
                    ) {
                        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                if (isAr) "ما الفيديو الذي تريد صنعه اليوم؟" else "Bugün hangi videoyu oluşturmak istiyorsunuz?",
                                color = MaterialTheme.colorScheme.onPrimary,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                if (isAr) "اكتب فكرتك لإنشاء مسودة أولية." else "İlk taslağı oluşturmak için fikrinizi yazın.",
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.88f)
                            )
                            OutlinedTextField(
                                value = idea,
                                onValueChange = { idea = it },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text(if (isAr) "مثال: فيديو علمي عن الحفارات..." else "Örn: Ekskavatörler hakkında bilim videosu...") },
                                minLines = 2,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface
                                )
                            )
                            Button(
                                onClick = {
                                    plan = makePlan(idea, language)
                                    selectedTab = 1
                                },
                                enabled = idea.isNotBlank(),
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                            ) {
                                Icon(Icons.Default.AutoAwesome, null)
                                Spacer(Modifier.width(8.dp))
                                Text(if (isAr) "إنشاء مسودة المحتوى" else "İçerik taslağı oluştur")
                            }
                        }
                    }
                    Text(if (isAr) "أقسام الاستوديو" else "Stüdyo bölümleri",
                        style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    FeatureCard(
                        icon = { Icon(Icons.Default.TrendingUp, null) },
                        title = if (isAr) "الترندات والأفكار" else "Trendler ve fikirler",
                        description = if (isAr) "اكتشاف الموضوعات وتحليل فرص المحتوى." else "Konuları keşfetme ve içerik fırsatlarını analiz etme.",
                        status = if (isAr) "قيد التطوير" else "Geliştiriliyor"
                    )
                    FeatureCard(
                        icon = { Icon(Icons.Default.Movie, null) },
                        title = if (isAr) "صناعة الفيديو" else "Video üretimi",
                        description = if (isAr) "السيناريو والصوت والمشاهد والمونتاج." else "Senaryo, ses, sahneler ve video düzenleme.",
                        status = if (isAr) "قيد التطوير" else "Geliştiriliyor"
                    )
                    FeatureCard(
                        icon = { Icon(Icons.Default.MonetizationOn, null) },
                        title = if (isAr) "إدارة تحقيق الدخل" else "Gelir yönetimi",
                        description = if (isAr) "متابعة فرص الربح والإيرادات والتكاليف." else "Gelir fırsatlarını, kazançları ve maliyetleri izleme.",
                        status = if (isAr) "قيد التطوير" else "Geliştiriliyor"
                    )
                }
                1 -> {
                    Text(if (isAr) "مسودة المحتوى" else "İçerik taslağı",
                        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    if (plan == null) {
                        EmptyState(
                            message = if (isAr) "لا توجد مسودة بعد. ارجع إلى الرئيسية وأدخل فكرة فيديو." else "Henüz taslak yok. Ana sayfaya dönüp bir video fikri girin.",
                            action = if (isAr) "العودة إلى الرئيسية" else "Ana sayfaya dön",
                            onClick = { selectedTab = 0 }
                        )
                    } else {
                        val p = plan!!
                        PlanSection(if (isAr) "العنوان المقترح" else "Önerilen başlık", p.title)
                        PlanSection(if (isAr) "الافتتاحية الجاذبة" else "Dikkat çekici açılış", p.hook)
                        PlanSection(if (isAr) "مسودة السيناريو" else "Senaryo taslağı", p.script)
                        PlanSection(if (isAr) "الوصف" else "Açıklama", p.caption)
                        PlanSection(if (isAr) "الوسوم المقترحة" else "Önerilen etiketler", p.hashtags)
                        Button(
                            onClick = {
                                val full = "${p.title}\n\n${p.hook}\n\n${p.script}\n\n${p.caption}\n\n${p.hashtags}"
                                clipboard.setText(AnnotatedString(full))
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Default.ContentCopy, null)
                            Spacer(Modifier.width(8.dp))
                            Text(if (isAr) "نسخ المسودة كاملة" else "Taslağın tamamını kopyala")
                        }
                        Text(
                            if (isAr) "تنبيه: هذه مسودة قالبية تعمل محلياً، وليست نتيجة بحث أو توليد ذكاء اصطناعي متصل. تحقق من الحقائق وأضف المصادر قبل النشر."
                            else "Not: Bu, yerel çalışan şablon tabanlı bir taslaktır; canlı araştırma veya bağlı yapay zekâ çıktısı değildir. Yayından önce bilgileri doğrulayın ve kaynak ekleyin.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                else -> {
                    Text(if (isAr) "جدولة المحتوى" else "İçerik takvimi",
                        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    EmptyState(
                        message = if (isAr) "قسم الجدولة قيد التطوير. لم يتم ربط النشر التلقائي أو الحسابات بعد." else "Zamanlama bölümü geliştiriliyor. Otomatik yayınlama veya hesap bağlantıları henüz etkin değil.",
                        action = if (isAr) "العودة إلى الرئيسية" else "Ana sayfaya dön",
                        onClick = { selectedTab = 0 }
                    )
                }
            }
            Text(
                if (isAr) "نسخة تطويرية: بعض الأقسام لا تزال قيد الإنشاء." else "Geliştirme sürümü: Bazı bölümler hâlâ yapım aşamasında.",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun PlanSection(title: String, body: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun EmptyState(message: String, action: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(message, style = MaterialTheme.typography.bodyMedium)
            OutlinedButton(onClick = onClick) { Text(action) }
        }
    }
}

@Composable
private fun FeatureCard(
    icon: @Composable () -> Unit,
    title: String,
    description: String,
    status: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(13.dp),
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.09f)
            ) {
                Box(Modifier.size(46.dp), contentAlignment = Alignment.Center) { icon() }
            }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(description, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(status, style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary)
            }
        }
    }
}
