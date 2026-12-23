# Viral AI Studio — Geliştirme sürümü 0.2

## Bu sürümde çalışanlar
- Kotlin ve Jetpack Compose ile Android arayüzü.
- RTL/LTR yönleri ve kalıcı dil tercihiyle Arapça/Türkçe arayüz.
- Video fikri girerek yerel bir taslak oluşturma: başlık, açılış, senaryo, açıklama ve etiketler.
- Taslağı içerik ekranında görüntüleme ve panoya kopyalama.
- Geliştirme durumunu açıklayan zamanlama ekranı.

## Sınırlamalar
Taslak oluşturucu yerel şablonlar kullanır; bağlı bir yapay zekâ modeli veya arama motoru değildir. Video/ses üretimi, canlı trend araştırması, platformlara yayınlama, bulut hizmeti ve gelir paneli henüz yoktur. Bu sürüm nihai ürün değildir.

## Derleme
Android SDK 35, JDK 17 ve uyumlu Gradle gerekir:
```bash
gradle assembleDebug
```
Beklenen APK yolu: `app/build/outputs/apk/debug/app-debug.apk`
