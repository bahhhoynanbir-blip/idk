# Denezo Client (mod) v0.1.0 — Fabric 1.21.11

Sadece istemci. Denezo Client launcher'ı bu modu otomatik kurar ve kilitler (silinemez, kapatılamaz).

- **Ana menü:** Vanilla menünün yerine Denezo resmi. Sadece saçlar dalgalanır (çizim yok, hazır resim). Butonlar solda, yarı saydam cam.
- **Sağ Shift:** Modül listesi. Şimdilik 2 modül:
  - **Şeytan Kanatları** (Kozmetik): siyah/kızıl kanatlar ve kırmızı hale. Boyut ve çırpma ayarlı. Sadece kendi karakterinde, üçüncü kişi bakışında görünür.
  - **Fullbright**: karanlıkta her yer aydınlık (sadece istemcide).
- **ESC menüsü:** Arka plan da aynı resim (modül listesinden kapatılabilir).

Ayar dosyası: `config/denezoclient.properties`.

## Derleme (GitHub)
1. Bu klasörün içindekileri yeni bir repoya yükle (repo adında nokta olmasın).
2. Actions > Build jar çalışınca `DenezoClient-jar` artifact'ından `DenezoClient-0.1.0.jar` iner.
3. Jar'ı launcher'ın `bundled-mods/` klasörüne koy (launcher kilitli paket olarak kurar).

Not: Resim sana ait kaynaktandır; yayınlarsan kullanım hakkı senin sorumluluğundadır. Kod gerçek Minecraft ile derlenip denenmedi.
