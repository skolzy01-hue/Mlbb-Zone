# MLBB Zone

Mobile Legends: Bang Bang için kahraman ve item rehberi, sosyal bölüm ve profil ekranları içeren Android uygulaması.

## Durum

- [x] Kahraman listesi, rol ve koridor filtreleri, detay sayfası
- [x] İtem ızgarası ve detay penceresi
- [x] Profil ve tema seçimi (sistem, açık, koyu)
- [ ] Google ile giriş (Firebase Authentication)
- [ ] Sosyal bölüm (haftalık yarışma)
- [ ] Spotify bağlantısı

## Kurulum

1. Android Studio ile projeyi aç.
2. Firebase projesi oluşturulduktan sonra `google-services.json` dosyasını `app/` klasörüne koy. Dosya yoksa uygulama yine derlenir, sadece Firebase eklentisi devreye girmez.
3. Çalıştır.

## Veri

Kahraman ve item verileri `app/src/main/java/com/kuzey/mlbbzone/data/GameData.kt` dosyasında tutulur. Veri değişince yeni bir sürüm yayınlanır.
