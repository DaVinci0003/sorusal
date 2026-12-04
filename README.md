# SoruSal

Capacitor tabanlı SoruSal Android uygulaması.

## GitHub Actions
`main` dalına gönderildiğinde veya Actions > Run workflow ile çalıştırıldığında APK derlenir. Çıktı `SoruSal-APK` adlı Artifact olarak yüklenir.

## Android kaynakları
Widget kaynakları ve Android launcher simgeleri `android/app/src/main` altındadır. Launcher simgeleri `www/icon.svg` dosyasından üretilmiştir. Workflow, Android platformunu gerekirse yeniden oluşturur; ardından bu repodaki `res` ve Java kaynaklarını Android projesine kopyalar ve widget receiver kaydını Manifest'e ekler.
