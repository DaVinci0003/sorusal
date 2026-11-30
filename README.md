# Soru Sal (v4)

## Yenilikler
- **Gerçek Android 2x2 Widget:** `SoruSalWidgetProvider` sınıfı, `MainActivity` JavaScript köprüsü (`SoruSalNative.updateWidgetProgress`) ve `patch_manifest.py` eklendi.
- **Ayarlar > Renk ve Çark:** Seçilen çark stili doğrudan ana sayfadaki sol hedef halkasının şeklini anlık değiştirir.
- **GitHub Actions İpucu:** `npx cap add android` sonrasında `MainActivity.java` içine `SoruSalNative` arayüzünü ekleyip `patch_manifest.py` ile `AndroidManifest.xml` içine `<receiver>` kaydını eklediğinizde telefonun widget menüsünde **Soru Sal** doğrudan görünür.
