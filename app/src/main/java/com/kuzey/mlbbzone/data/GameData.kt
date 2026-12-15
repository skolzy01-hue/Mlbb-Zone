package com.kuzey.mlbbzone.data

// Kahraman ve item verileri uygulamanın içinde tutulur.
// Yeni kahraman ya da item eklemek için bu listeleri düzenleyip yeni sürüm yayınlarsın.
//
// Koridor bilgileri oyun ekranlarından girildi.
// Rolleri mlbbhub.com listesinden alındı. Birden fazla rolü olan kahramanlarda ilk rol seçildi.
object GameData {

    /** Karakter görseli: assets/heroes klasöründe name.png olarak tutulur. Dosya yoksa baş harf görünür. */
    private fun heroImage(name: String): String =
        "file:///android_asset/heroes/" + name.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_') + ".png"

    /**
     * Önerilen buildler. Granger: 2. sıradaki profesyonel plan (Tak1., %82 kazanma, 1729 maç).
     * Amblem adları henüz girilmedi; ekran görüntüsündeki 4 amblem ikonu eşleştirilmeli.
     */
    private val heroBuilds: Map<String, HeroBuild> = mapOf(
        "Granger" to HeroBuild(
            items = listOf(
                "Avcı Darbesi",
                "Gök Kıran",
                "Sihirli Bot",
                "Korkunç Silah",
                "Umutsuzluk Kılıcı",
                "Atlantis Kargısı"
            ),
            emblem = "Amblem seti henüz adlandırılmadı",
            battleSpell = "Işınlan"
        ),
        "Alice" to HeroBuild(
            items = listOf("Sihirli Bot", "Vahşi Güç Zırhı", "Kâhin", "Konsantre Enerji", "Azapdar Omuzluğu", "Kader Saati"),
            emblem = "Amblem seti henüz adlandırılmadı",
            battleSpell = "Pençe"
        ),
        "Tigreal" to HeroBuild(
            items = listOf("Sürat Botu", "Fâni Zaman", "Ayaz", "Valkür'ün Kalkanı", "Antik Zırh", "Azapdar Omuzluğu"),
            emblem = "Amblem seti henüz adlandırılmadı",
            battleSpell = "Işınlan"
        ),
        "Akai" to HeroBuild(
            items = listOf("Sürat Botu", "Gök Gürültüsü Kemeri", "Ayaz", "Azapdar Omuzluğu", "Parlak Zırh", "Lanetli Miğfer"),
            emblem = "Amblem seti henüz adlandırılmadı",
            battleSpell = "Taşlaştır"
        ),
        "Franco" to HeroBuild(
            items = listOf("Sürat Botu", "Kış Tacı", "Fâni Zaman", "Ayaz", "Valkür'ün Kalkanı", "Ölümsüzlük"),
            emblem = "Amblem seti henüz adlandırılmadı",
            battleSpell = "Işınlan"
        )
    )

    /** Yetenekler: sıra pasif, Q (1. beceri), W (2. beceri), ulti. Granger ekran görüntülerinden. */
    private val heroAbilities: Map<String, List<HeroAbility>> = mapOf(
        "Belerick" to listOf(
            ab(
                slot = "Pasif",
                name = "Ölümcül Dikenler",
                tags = "Güçlendirme",
                cooldown = null,
                description = "Belerick'in ekipmanlardan ve amblemlerden elde ettiği Can %30 artar.\n\nBeceri Can Çalması %25.\n55 (+5*Kahraman Seviyesi) (+ kendi canının %1.8'i) Büyü Hasarı; 0.4 saniyede bir tetiklenebilir.",
                icon = "file:///android_asset/skills/belerick_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "Kadim Tohum",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "8.0",
                description = "Belerick hedeflenen alana Kadim Tohum fırlatır. Minyonlara %80 fazla hasar verir.\n\n· Bekleme Süresi: Sv.1 8.0 · Sv.2 7.6 · Sv.3 7.2 · Sv.4 6.8 · Sv.5 6.4 · Sv.6 6.0\n· Beceri Maliyeti: 60 · 66 · 72 · 78 · 84 · 90 Mana\n· Taban Hasar: 200 · 220 · 240 · 260 · 280 · 300\n· Ekstra Hasar: 200 · 220 · 240 · 260 · 280 · 300",
                icon = "file:///android_asset/skills/belerick_q.png"
            ),
            ab(
                slot = "W",
                name = "Doğa Darbesi",
                tags = "Hız Artışı · İyileştirme",
                cooldown = "14.0",
                description = "Belerick doğa darbesi ile hasar verir ve Can yeniler.\n\n· Bekleme Süresi: Sv.1 14.0 · Sv.2 13.4 · Sv.3 12.8 · Sv.4 12.2 · Sv.5 11.6 · Sv.6 11.0\n· Beceri Maliyeti: 60 · 70 · 80 · 90 · 100 · 110 Mana\n· Taban Hasar: 300 · 330 · 360 · 390 · 420 · 450\n· Can Yenileme: 240 · 288 · 336 · 384 · 432 · 480",
                icon = "file:///android_asset/skills/belerick_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Tabiatın Hiddeti",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "50.0",
                description = "Belerick alan hasarı verip rakipleri kontrol eder.\n\n· Bekleme Süresi: Sv.1 50.0 · Sv.2 46.0 · Sv.3 42.0\n· Beceri Maliyeti: 150 Mana\n· Taban Hasar: 100 · 150 · 200",
                icon = "file:///android_asset/skills/belerick_ult.png"
            ),
        ),
        "Khufra" to listOf(
            ab(
                slot = "Pasif",
                name = "Büyü Laneti",
                tags = "İyileştirme · Hasar",
                cooldown = null,
                description = "Khufra'nın büyü laneti ile ilgili pasif yeteneği.",
                icon = "file:///android_asset/skills/khufra_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "Tiranın İntikamı",
                tags = "Sıçrama · Kontrol",
                cooldown = "15.0",
                description = "Khufra hedef yöne sıçrar ve yolundaki rakiplere hasar verip onları havaya savurur.\n\n· Bekleme Süresi: Sv.1 15.0 · Sv.2 14.0 · Sv.3 13.0 · Sv.4 12.0 · Sv.5 11.0 · Sv.6 10.0\n· Beceri Maliyeti: 80 · 85 · 90 · 95 · 100 · 105 Mana\n· Yol Hasarı: 50 · 60 · 70 · 80 · 90 · 100\n· Havaya Savurma Hasarı: 50 · 60 · 70 · 80 · 90 · 100",
                icon = "file:///android_asset/skills/khufra_q.png"
            ),
            ab(
                slot = "W",
                name = "Zıplayan Top",
                tags = "Yavaşlatma · Güçlendirme",
                cooldown = "10.0",
                description = "Khufra zıplayan bir top yaratır ve savunmasını artırır.\n\n· Bekleme Süresi: Sv.1 10.0 · Sv.2 9.5 · Sv.3 9.0 · Sv.4 8.5 · Sv.5 8.0 · Sv.6 7.5\n· Beceri Maliyeti: 70 · 75 · 80 · 85 · 90 · 95 Mana\n· Savunma Artışı: %30 · %44 · %58 · %72 · %86 · %100\n· Taban Hasar: 50 · 60 · 70 · 80 · 90 · 100",
                icon = "file:///android_asset/skills/khufra_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Tiranın Öfkesi",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "50.0",
                description = "Khufra alan hasarı verir ve rakipleri yavaşlatır.\n\n· Bekleme Süresi: Sv.1 50 · Sv.2 45 · Sv.3 40\n· Beceri Maliyeti: 150 · 200 · 250 Mana\n· Taban Hasar: 300 · 450 · 600\n· Yavaşlatma Süresi: 1.25 · 1.5 · 1.75 saniye",
                icon = "file:///android_asset/skills/khufra_ult.png"
            ),
        ),
        "Esmeralda" to listOf(
            ab(
                slot = "Pasif",
                name = "Ay-Yıldız Sandığı",
                tags = "Güçlendirme · Kalkan",
                cooldown = null,
                description = "Esmeralda'nın ay-yıldız sandığı ile ilgili pasif yeteneği.",
                icon = "file:///android_asset/skills/esmeralda_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "Buzul Ay Kalkanı",
                tags = "Kalkan · Güçlendirme",
                cooldown = "8.0",
                description = "Esmeralda kendisine bir kalkan oluşturur.\n\n· Beceri Maliyeti: 40 · 48 · 56 · 64 · 72 · 80 Mana\n· Temel Kalkan: 500 · 600 · 700 · 800 · 900 · 1000",
                icon = "file:///android_asset/skills/esmeralda_q.png"
            ),
            ab(
                slot = "W",
                name = "Yıldız Tozu Dansı",
                tags = "Alan Hasarı · Güçlendirme",
                cooldown = "4.5",
                description = "Esmeralda yıldız tozu dansı ile alan hasarı verir.\n\n· Bekleme Süresi: Sv.1 4.5 · Sv.2 4.3 · Sv.3 4.1 · Sv.4 3.9 · Sv.5 3.7 · Sv.6 3.5\n· Beceri Maliyeti: 35 · 42 · 49 · 56 · 63 · 70 Mana\n· Taban Hasar: 240 · 280 · 320 · 360 · 400 · 440\n· Ekstra Hasar: 300 · 350 · 400 · 450 · 500 · 550",
                icon = "file:///android_asset/skills/esmeralda_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Ay Düşüşü",
                tags = "Ani Hasar · Sıçrama",
                cooldown = "30.0",
                description = "Esmeralda ayı üzerine düşürerek hasar verir.\n\n· Bekleme Süresi: Sv.1 30 · Sv.2 25 · Sv.3 20\n· Beceri Maliyeti: 100 · 150 · 200 Mana\n· Taban Hasar: 350 · 500 · 650\n· Ekstra Hasar: 350 · 500 · 650",
                icon = "file:///android_asset/skills/esmeralda_ult.png"
            ),
        ),
        "Terizla" to listOf(
            ab(
                slot = "Pasif",
                name = "Demirci Vücudu",
                tags = "Güçlendirme",
                cooldown = null,
                description = "Terizla'nın demirci vücudu ile ilgili pasif yeteneği.",
                icon = "file:///android_asset/skills/terizla_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "İntikam Saldırısı",
                tags = "Alan Hasarı · Hız Artışı",
                cooldown = "8.5",
                description = "Terizla intikam saldırısı ile alan hasarı verir ve hareket hızı kazanır.\n\n· Yarma Hasarı: 300 · 330 · 360 · 390 · 420 · 450\n· Hareket Hızı Bonusu: %15 - %40\n· Patlama Hasarı: 300 · 330 · 360 · 390 · 420 · 450",
                icon = "file:///android_asset/skills/terizla_q.png"
            ),
            ab(
                slot = "W",
                name = "İnfaz Saldırısı",
                tags = "Ani Hasar · Yavaşlatma",
                cooldown = "9.0",
                description = "Terizla infaz saldırısı ile hasar verir ve rakipleri yavaşlatır.\n\n· Bekleme Süresi: Sv.1 9.0 · Sv.2 8.0 · Sv.3 7.0 · Sv.4 6.0 · Sv.5 5.0 · Sv.6 4.0\n· Taban Hasar: 90 · 135 · 180 · 225 · 270 · 315\n· Yüksek Hasar: 225 · 270 · 315 · 360 · 405 · 450\n· Minyon Hasar Oranı: %80 - %100",
                icon = "file:///android_asset/skills/terizla_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Ceza Noktası",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "50.0",
                description = "Terizla alana ceza noktası koyar, rakipleri çeker ve hasar verir.\n\n· Bekleme Süresi: Sv.1 50 · Sv.2 43 · Sv.3 36\n· Darbe Hasarı: 300 · 450 · 600\n· Yavaşlatma: %25 · %35 · %45\n· Çekme Hasarı: 150 · 200 · 250",
                icon = "file:///android_asset/skills/terizla_ult.png"
            ),
        ),
        "Baxia" to listOf(
            ab(
                slot = "Pasif",
                name = "Baxia İşareti",
                tags = "Güçlendirme · Zayıflatma",
                cooldown = null,
                description = "Baxia'nın işareti ile ilgili pasif yeteneği.",
                icon = "file:///android_asset/skills/baxia_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "Baxia-Kalkan Birliği",
                tags = "Hız Artışı · Kontrol",
                cooldown = "18.0",
                description = "Baxia ve müttefikleri kalkan birliği oluşturur.\n\n· Bekleme Süresi: Sv.1 18.0 · Sv.2 17.4 · Sv.3 16.8 · Sv.4 16.2 · Sv.5 15.6 · Sv.6 15.0\n· Beceri Maliyeti: 100 · 110 · 120 · 130 · 140 · 150 Mana\n· Taban Hasar: 300 · 320 · 340 · 360 · 380 · 400",
                icon = "file:///android_asset/skills/baxia_q.png"
            ),
            ab(
                slot = "W",
                name = "Kalkan Ruhu",
                tags = "Hasar · Yavaşlatma",
                cooldown = "7.0",
                description = "Baxia kalkan ruhu ile hasar verir ve rakipleri yavaşlatır.\n\n· Bekleme Süresi: Sv.1 7.0 · Sv.2 6.6 · Sv.3 6.2 · Sv.4 5.8 · Sv.5 5.4 · Sv.6 5.0\n· Beceri Maliyeti: 20 · 24 · 28 · 32 · 36 · 40 Mana\n· Taban Hasar: 120 · 140 · 160 · 180 · 200 · 220",
                icon = "file:///android_asset/skills/baxia_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Kaplumbağa'nın Kudreti",
                tags = "Hız Artışı · Alan Hasarı",
                cooldown = "40.0",
                description = "Baxia kaplumbağa kudretini kullanarak hız kazanır ve alan hasarı verir.\n\n· Bekleme Süresi: Sv.1 40 · Sv.2 35 · Sv.3 30\n· Beceri Maliyeti: 150 · 175 · 200 Mana\n· Süre: 10 · 12 · 14 saniye\n· Taban Hasar: 40 · 45 · 50\n· Hasar Azaltma Artışı: %200 · %230 · %260",
                icon = "file:///android_asset/skills/baxia_ult.png"
            ),
        ),
        "Minotaur" to listOf(
            ab(
                slot = "Pasif",
                name = "Öfkenin Tezahürü",
                tags = "Güçlendirme",
                cooldown = null,
                description = "Minotaur bir beceri kullandıktan sonra Motivasyon edinir ve 3 saniye boyunca rakip kahramanlardan aldığı hasarın 5 (+1*Kahraman Seviyesi)% kadarı Can yeniler.\n\n· Öfkeli Durum: Motivasyon'dan edinilen Can Yenilemesi 200% olur.",
                icon = "file:///android_asset/skills/minotaur_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "Umutsuzluk Vuruşu",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "12.0",
                description = "Minotaur hedeflenen noktaya atlar ve oradaki rakiplere 325 (+60% Fiziksel Saldırı) Fiziksel Hasar verip onları kısa süreliğine havaya savurur. Yakalanan rakipler aynı zamanda %40 yavaşlar ve Minotaur da 2 saniye boyunca Temel Saldırılarını geliştirir. (Gelişmiş Temel Saldırılar ekstra 25 (+5% Can) Fiziksel Hasar verir.)\n\n· Öfkeli Durum: Minotaur'un atlaması daha geniş bir alana etki eder ve fazladan 25 (+5% Can) Fiziksel Hasar verir.\n\n· Bekleme Süresi: Sv.1 12.0 · Sv.2 11.5 · Sv.3 11.0 · Sv.4 10.5 · Sv.5 10.0 · Sv.6 9.5\n· Taban Hasar: 325 · 360 · 395 · 430 · 465 · 500",
                icon = "file:///android_asset/skills/minotaur_q.png"
            ),
            ab(
                slot = "W",
                name = "Motivasyon Kükreyişi",
                tags = "İyileştirme · Güçlendirme",
                cooldown = "10.0",
                description = "Minotaur kendisini ve yakınındaki en düşük Cana sahip dost kahramanı iyileştirerek ikisi için de 220 (+60% Büyü Gücü) Can yeniler. Ayrıca Kaybettiği Canın değerinin %8 kadarını ek olarak yeniler.\n\n· Öfkeli Durum: Minotaur kendisini ve yakınındaki tüm dost kahramanları iyileştirir.\n\n· Bekleme Süresi: Sv.1 10.0 · Sv.2 9.5 · Sv.3 9.0 · Sv.4 8.5 · Sv.5 8.0 · Sv.6 7.5\n· Can Yenileme: 220 · 240 · 260 · 280 · 300 · 320",
                icon = "file:///android_asset/skills/minotaur_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Minoslu Öfkesi",
                tags = "Kontrol",
                cooldown = "60.0",
                description = "Öfke bana yıkım gücü veriyor!\n\nMinotaur, Öfkeli Duruma girerek yere 3 ağır darbe indirir. İlk 2 darbe yakındaki rakiplere 180 (+85% Fiziksel Saldırı) Fiziksel Hasar verip onları %60 yavaşlatırken, son darbe ise 200 (+85% Fiziksel Saldırı) Gerçek Hasar verip onları 0.8 saniyeliğine havaya savurur. Minotaur yere darbeler indirdiği esnada Kontrol Bağışıklığı kazanır.\n\nÖfkeli Durum 12 saniye sürer ve bu süreçte Minotaur'un diğer becerileri gelişir.\n\n· Bekleme Süresi: Sv.1 60.0 · Sv.2 55.0 · Sv.3 50.0\n· Taban Hasar: 180 · 240 · 300\n· Gerçek Hasar: 200 · 250 · 300",
                icon = "file:///android_asset/skills/minotaur_ult.png"
            )
        ),
        "Johnson" to listOf(
            ab(
                slot = "Pasif",
                name = "Elektronik Hava Yastığı",
                tags = "Kalkan",
                cooldown = null,
                description = "Johnson'ın canı %30 altına düştüğünde 10 saniyeliğine 300 (+700% Büyü Gücü) hasar emebilen bir kalkan kazanır. Bu etkinin 100 saniye bekleme süresi vardır.",
                icon = "file:///android_asset/skills/johnson_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "Darbeli Anahtar",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "8.0",
                description = "Johnson, hedeflenen noktaya İngiliz anahtarı fırlatarak oradaki rakiplere 120 (+220% Büyü Gücü) Büyü Hasarı verir ve onları 0.8 saniyeliğine sersemletir.\n\n· Taban Hasar: Sv.1 120 · Sv.2 140 · Sv.3 160 · Sv.4 180 · Sv.5 200 · Sv.6 220",
                icon = "file:///android_asset/skills/johnson_q.png"
            ),
            ab(
                slot = "W",
                name = "Elektromanyetik Dalgalar",
                tags = "Alan Hasarı · Yavaşlatma",
                cooldown = "10.0",
                description = "Johnson kalkanını kaldırarak hedeflenen yönde yelpaze şeklindeki bir alanda bulunan rakiplere sürekli olarak 120 (+60% Büyü Gücü) Büyü Hasarı verir ve 2 saniyeliğine Hareket Hızlarını ve Savunma değerlerini %10 azaltır (3 yükle sınırlıdır).\n\nJohnson bu süreçte Temel Saldırı atabilir ve diğer becerilerini kullanabilir.\n\n· Bekleme Süresi: Sv.1 10.0 · Sv.2 9.6 · Sv.3 9.2 · Sv.4 8.8 · Sv.5 8.4 · Sv.6 8.0\n· Taban Hasar: 120 · 140 · 160 · 180 · 200 · 220",
                icon = "file:///android_asset/skills/johnson_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Kökle Gazı",
                tags = "Değişim · Kontrol",
                cooldown = "36.0",
                description = "Pasif: Johnson'ın Büyü Gücü değeri %10 artar.\n\n· Aktif: Johnson bir arabaya dönüşür. Yakınındaki dost kahramanlar Arabaya Atla butonunu kullanarak onunla seyahat edebilir (aynı anda sadece 1 kişi binebilir). Araba bir rakip kahramana çarptığında patlar ve yakındaki rakiplere 300 (+240% Büyü Gücü) - 450 (+360% Büyü Gücü) Büyü Hasarı vererek onları 0.5-1 saniyeliğine sersemletir (sürüş süresiyle orantılıdır). Ayrıca çarpma konumunda elektrikli bir alan oluşturarak içerisindeki rakiplere sürekli olarak 60 (+20% Büyü Gücü) Büyü Hasarı verir ve onları yavaşlatır.\nJohnson bu beceriyi kullandığında konumu 3 saniye boyunca rakiplere görünür hâle gelir.\n\n· Bekleme Süresi: Sv.1 36.0 · Sv.2 33.0 · Sv.3 30.0\n· Savunma Bonusu: %10 · %20 · %30\n· Minimum Hasar: 300 · 350 · 400",
                icon = "file:///android_asset/skills/johnson_ult.png"
            )
        ),
        "Gatotkaca" to listOf(
            ab(
                slot = "Pasif",
                name = "Çelik Kemikler",
                tags = "Güçlendirme · İyileştirme",
                cooldown = null,
                description = "Gatotkaca kendi kaybettiği Canının %2 kadarı Kalkan kazanır (200 ile sınırlıdır). Aldığı her 300 hasar başına (hasar azaltmadan önce hesaplanır) 5 Öfke kazanır (100 ile sınırlıdır).\n\n25 Öfkeye ulaştığında Gatotkaca'nın bir sonraki Temel Saldırısı gelişir ve tüm Öfkesini tüketerek (100% Fiziksel Saldırı) (+200% Büyü Gücü) (+ 8.2-11 * Tüketilen Öfke) Büyü Hasarı verir (kahraman seviyesiyle orantılıdır) ve (8 * Tüketilen Öfke) Can yeniler.",
                icon = "file:///android_asset/skills/gatotkaca_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "Demir Yumruk Patlaması",
                tags = "Alan Hasarı · Yavaşlatma",
                cooldown = "8.0",
                description = "Gatotkaca yere vurarak hedeflenen doğrultuda parçalanmış bir bölge oluşturur ve oradaki rakiplere 200 (+150% Büyü Gücü) Büyü Hasarı verir. Parçalanmış bölgedeki rakipler her saniye 100 (+20% Büyü Gücü) Büyü Hasarı alır ve %30 yavaşlar.\n\n· Bekleme Süresi: Sv.1 8.0 · Sv.2 7.6 · Sv.3 7.2 · Sv.4 6.8 · Sv.5 6.4 · Sv.6 6.0\n· Taban Hasar: 200 · 220 · 240 · 260 · 280 · 300\n· Sürekli Hasar: 100 · 110 · 120 · 130 · 140 · 150",
                icon = "file:///android_asset/skills/gatotkaca_q.png"
            ),
            ab(
                slot = "W",
                name = "Kırılmaz",
                tags = "Kontrol · Sıçrama",
                cooldown = "12.0",
                description = "Gatotkaca odaklanmaya başlar ve ardından bir savaş narasıyla hedeflenen yöne atılır. Ayrıca yolu üzerindeki rakipleri kışkırtarak kendisine saldırmaya zorlar ve onlara 0.9 - 1.5 saniye boyunca 200 (+100% Büyü Gücü) Büyü Hasarı verir. Kışkırtma süresi ve atılma mesafesi, odaklanma süresiyle orantılıdır. Bu beceriyi atılma hamlesinden önce iptal etmek kalan bekleme süresinin %50 kadarını iade eder.\n\n· Bekleme Süresi: Sv.1 12.0 · Sv.2 11.6 · Sv.3 11.2 · Sv.4 10.8 · Sv.5 10.4 · Sv.6 10.0\n· Taban Hasar: 200 · 220 · 240 · 260 · 280 · 300",
                icon = "file:///android_asset/skills/gatotkaca_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Koruyucu Avatar",
                tags = "Kontrol · Sıçrama",
                cooldown = "54.0",
                description = "Bir adım dünyayı korku içinde bırakır.\n\nGatotkaca hedeflenen noktaya atlar ve yakaladığı rakiplere 500 (+300% Büyü Gücü) Büyü Hasarı verip onları 1 saniyeliğine havaya savurur. Alanın merkezine yakın olan rakipler daha uzun süre havaya savrulurken alanın kenarındaki rakipler ise becerinin merkezine çekilir.\n\nKamera, beceri göstergesiyle birlikte hareket eder ancak fazladan görüş sağlamaz.\n\n· Bekleme Süresi: Sv.1 54.0 · Sv.2 50.0 · Sv.3 46.0\n· Taban Hasar: 500 · 750 · 1000",
                icon = "file:///android_asset/skills/gatotkaca_ult.png"
            )
        ),
        "Grock" to listOf(
            ab(
                slot = "Pasif",
                name = "Taştan Tabya",
                tags = "Güçlendirme",
                cooldown = null,
                description = "Grock can değerinin %14 kadarı kalkan kazanır ve bir sonraki Temel Saldırısını hedefin can değerinin %4 (+2% Kalkan Gücü) kadarı Fiziksel Hasar verecek şekilde güçlendirir (kahraman olmayan birimlere karşı en fazla 300 (+20*Kahraman Seviyesi)). Bekleme Süresi: 18 - 12 saniye (seviyeyle azalır). Bir duvarın dibindeyken bu bekleme süresi %200 azalır.\n\nGrock'un becerileri kesintiye uğratılamaz ve kalkan etkinken ekstra %30 (+6*Kahraman Seviyesi) Kalkan kazanır.",
                icon = "file:///android_asset/skills/grock_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "Heybetli Savuruş",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "8.0",
                description = "Grock heybetli bir savurma hamlesi yapar ve vurduğu rakiplere 240 (+100% Ekstra Fiziksel Saldırı) Fiziksel Hasar verir. Arkasında duvar bulunan rakipler bu saldırıya yakalanınca duvara çarpıp havaya savrulur ve Can değerinin %4 (+2% Kalkan Gücü) kadarı ekstra Fiziksel Hasar alır (kahraman olmayan birimlere karşı en fazla 300 (+20*Kahraman Seviyesi)). Arkasında duvar bulunmayan rakipler ise sadece hafifçe geriye savrulur.\n\n· Bekleme Süresi: Sv.1 8.0 · Sv.2 7.6 · Sv.3 7.2 · Sv.4 6.8 · Sv.5 6.4 · Sv.6 6.0\n· Taban Hasar: 240 · 280 · 320 · 360 · 400 · 440",
                icon = "file:///android_asset/skills/grock_q.png"
            ),
            ab(
                slot = "W",
                name = "Kaya Seddi",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "14.0",
                description = "Grock kısa bir odaklanmanın ardından hedeflenen alanda taştan bir duvar oluşturarak 100 (+60% Ekstra Fiziksel Saldırı) Fiziksel Hasar verir ve rakipleri kendine doğru çeker.\n\n· Tekrar Kullan: Duvar erkenden kaldırılır.\n\n· Bekleme Süresi: Sv.1 14.0 · Sv.2 13.2 · Sv.3 12.4 · Sv.4 11.6 · Sv.5 10.8 · Sv.6 10.0\n· Taban Hasar: 100 · 120 · 140 · 160 · 180 · 200",
                icon = "file:///android_asset/skills/grock_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Tektonik Yıkım",
                tags = "Sıçrama · Alan Hasarı",
                cooldown = "55.0",
                description = "Cesur insan hiçbir şeyden korkmaz.\n\nGrock ileri doğru fırlayarak Kontrol Bağışıklığı kazanır ve yolu üzerindeki rakiplere 100 (+50% Ekstra Fiziksel Saldırı) Fiziksel Hasar verir. Bir duvara çarptığında ise anında durur ve devasa bir patlama yaratarak yakındaki rakipleri 1 saniyeliğine havaya savurur ve onlara 650 (+300% Ekstra Fiziksel Saldırı) Fiziksel Hasar verir. Eğer bu beceri bir duvara çarpmazsa bekleme süresinin %50 kadarı iade edilir.\n\n· Bekleme Süresi: Sv.1 55.0 · Sv.2 50.0 · Sv.3 45.0\n· Taban Hasar: 100 · 100 · 100\n· Patlama Hasarı: 650 · 850 · 1050",
                icon = "file:///android_asset/skills/grock_ult.png"
            )
        ),
        "Hylos" to listOf(
            ab(
                slot = "Pasif",
                name = "Kan Çıkmazı",
                tags = "Güçlendirme",
                cooldown = null,
                description = "Hylos kazandığı her 2.5 Ekstra Can başına ekstra 1 Maksimum Mana kazanır.\nManası tükendiğinde Can tüketerek becerilerini kullanmaya devam edebilir.",
                icon = "file:///android_asset/skills/hylos_pasif.png"
            ),
            ab(
                slot = "Q",
                name = "Kanun ve Düzen",
                tags = "Kontrol · Hasar",
                cooldown = "12.0",
                description = "Hylos 3 saniyeliğine %50 Hareket Hızı kazanır ve bu süreçte bir sonraki Temel Saldırısını geliştirir. Gelişmiş Temel Saldırı 300 (+80% Büyü Gücü) Büyü Hasarı verip hedefi geriye savurur ve onu 1 saniye boyunca sersemletir.\n\nEkstra Hareket Hızı bu süre boyunca hızla azalır ve Gelişmiş Temel Saldırı kullanıldıktan sonra kaybolur.\n\n· Bekleme Süresi: Sv.1 12.0 · Sv.2 11.2 · Sv.3 10.4 · Sv.4 9.6 · Sv.5 8.8 · Sv.6 8.0\n· Beceri Maliyeti: 80 · 90 · 100 · 110 · 120 · 130\n· Taban Hasar: 300 · 350 · 400 · 450 · 500 · 550",
                icon = "file:///android_asset/skills/hylos_q.png"
            ),
            ab(
                slot = "W",
                name = "Gazap Çemberi",
                tags = "Alan Hasarı · Zayıflatma",
                cooldown = "1.0",
                description = "Hylos, Gazap Çemberi'ni açığa çıkararak çevresindeki rakiplere her saniye 100 (+20% Büyü Gücü) Büyü Hasarı verir, onları %4 yavaşlatır ve Saldırı Hızlarını 2.5 saniyeliğine %7.5 azaltır (8 yükle sınırlıdır). Her yük aynı zamanda rakibin Gazap Çemberi'nden alacağı hasarı %5 arttırır. Gazap Çemberi açık olduğu sürece her saniye 30 Mana tüketir.\n\n· Tekrar Kullan: Hylos, Gazap Çemberi'ni kapatır.\n\n· Beceri Maliyeti: 30 · 40 · 50 · 60 · 70 · 80\n· Saniye Başına Hasar: 100 · 130 · 160 · 190 · 220 · 250\n· Hareket Hızı Azaltma: %4 · %4 · %5 · %5 · %6 · %6\n· Saldırı Hızı Azaltma: %7.5 · %9 · %10.5 · %12 · %13.5 · %15\n· Hasar Bonusu: %5 · %8 · %11 · %14 · %17 · %20",
                icon = "file:///android_asset/skills/hylos_w.png"
            ),
            ab(
                slot = "Ulti",
                name = "Görkemli Yol",
                tags = "Hız Artışı · İyileştirme",
                cooldown = "40.0",
                description = "Hylos hedeflenen yöne 6 saniye süren devasa bir patika oluşturur ve bu patikanın üzerindeki rakiplerin Hareket Hızı 1 saniyeliğine %75 azalır.\nHylos patikanın üzerindeyken Yavaşlatma Bağışıklığı kazanır ve her saniye Can değerinin %3 kadarını yeniler. Patika üzerindeki dost kahramanlar ekstra %60 Hareket Hızı kazanırken rakip kahramanlar ise %25 yavaşlar.\n\n· Bekleme Süresi: Sv.1 40.0 · Sv.2 36.0 · Sv.3 32.0\n· Beceri Maliyeti: 150 · 300 · 450\n· Can Yenileme: %3 · %4 · %5\n· Hareket Hızı Bonusu: %60 · %65 · %70\n· Yavaşlatma Etkisi: %25 · %35 · %45",
                icon = "file:///android_asset/skills/hylos_ult.png"
            )
        ),
        "Granger" to listOf(
            HeroAbility(
                slot = "Pasif",
                name = "Kapriçyo",
                tags = "Hasar · Güçlendirme",
                cooldown = null,
                description = "Granger'ın kendine has İblis Avcısı Tabancası ve Topu, İblis Enerjisi ile çalışır. Her iki silah da 800 maksimum Enerji ile başlar. Tabanca her saniye 8% Enerji yenilerken Top her saniye 2% Enerji yeniler. Minyon veya orman canavarı kesildiğinde bu silahların maksimum Enerji miktarı kalıcı olarak sırasıyla 6 / 6 artar ve anında 5% / 5% Enerji yeniler. Bir rakip kahramandan skor veya asist alındığında ise her iki silahın maksimum Enerji değeri kalıcı olarak 12 artar ve anında 10% Enerji yeniler.\n\nHer 1% Bekleme Süresi Düşürme 2 Fiziksel Saldırı değerine dönüşür. İblis Enerjisi tüketimleri Enerji Tüketimi Azaltma etkilerinden yararlanmaz.",
                icon = "file:///android_asset/skills/granger_pasif.png"
            ),
            HeroAbility(
                slot = "Q",
                name = "Rapsodi",
                tags = "Ani Hasar",
                cooldown = "BS: 0.3",
                description = "Granger, Tabancasıyla 6 seri atış gerçekleştirir ve her atış 60 (+45% Fiziksel Saldırı) Fiziksel Hasar verip 70 Tabanca Enerjisi tüketir. Son atış kesin olarak kritik vurur. Ateş ederken Granger'ın Hareket Hızı 10% artar.\n\nEnerji bittiğinde veya beceri tekrar kullanıldığında Granger ateş etmeyi durdurur. Rapsodi'nin bekleme süresi yoktur ancak en az 420 Tabanca Enerjisi olduğunda kullanılabilir.\n\n· Taban Hasar: Sv.1 60 · Sv.2 68 · Sv.3 76 · Sv.4 84 · Sv.5 92 · Sv.6 100",
                icon = "file:///android_asset/skills/granger_q.png"
            ),
            HeroAbility(
                slot = "W",
                name = "Rondo",
                tags = "Sıçrama · Güçlendirme",
                cooldown = "BS: 12.0",
                description = "Granger, İblis Avcısı atışını kullanarak hedeflenen yöne atılır ve Tabancasına anında 15% Enerji yükler.\n\nRapsodi kullanıldığı esnada Rondo becerisi de kullanılabilir. Rapsodi bir rakibe her isabet ettiğinde, Rondo'nun bekleme süresi 0.5 saniye azalır.\n\n· Enerji Yenileme: Sv.1 15% · Sv.2 17% · Sv.3 19% · Sv.4 21% · Sv.5 23% · Sv.6 25%",
                icon = "file:///android_asset/skills/granger_w.png"
            ),
            HeroAbility(
                slot = "Ulti",
                name = "Ölüm Sonatı",
                tags = "Ani Hasar · Yavaşlatma",
                cooldown = "BS: 0.6 · Enerji Tüketimi: 250",
                description = "Granger, Topuyla hedeflenen yöne ateş ederek tutturduğu ilk rakip kahramana ve patlama yarıçapındaki diğer hedeflere 150 (+110% Fiziksel Saldırı) Fiziksel Hasar verir. Vurulan hedefler kısa bir süreliğine yavaşlar. Granger her atış sonrasında Joystick yönüne doğru yuvarlanabilir.\n\nRapsodi ateşlenirken Ölüm Sonatı kullanılabilir. Ölüm Sonatı'nın kısa bir bekleme süresi vardır ve her atış 250 Top Enerjisi tüketir.\n\n· Taban Hasar: Sv.1 150 · Sv.2 200 · Sv.3 250",
                icon = "file:///android_asset/skills/granger_ult.png"
            )
        ),
        "Alice" to listOf(
            ab(
                slot = "Pasif",
                icon = "file:///android_asset/skills/alice_pasif.png",
                name = "Kızıl Katliam Şöleni",
                tags = "Alan Hasarı · İyileştirme",
                cooldown = null,
                description = "Alice bir becerisiyle bir rakibe her vurduğunda 4 saniyeliğine 1 Kızıl yükü kazanır (2 yükle sınırlıdır). Maksimum yükte Katliam Şöleni aktifleşir.\n\n· Katliam Şöleni: Alice her 0.5 saniyede bir çevresindeki rakiplere 25 (+30% Büyü Gücü) (+ seviyeye bağlı olarak hedefin can değerinin 0.5% - 2.5% kadarı) Büyü Hasarı verir. Ayrıca 10 (+3% Ekstra Can) Can yeniler ve 8% Hareket Hızı kazanır. Becerileri bir rakip kahramana isabet ettiğinde süresi yenilenir.\n\nOrman canavarlarına verilen hasar 70 (+10*Kahraman Seviyesi) Büyü Hasarı ile sınırlıdır."
            ),
            ab(
                slot = "Q",
                icon = "file:///android_asset/skills/alice_q.png",
                name = "Kızıl Hüzme",
                tags = "Sıçrama · Alan Hasarı",
                cooldown = "BS: 12.0 · Beceri Can Çalması Oranı: 50%",
                description = "Alice ileriye Kan Enerjisi fırlatarak rakiplere 100 (+50% Büyü Gücü) Büyü Hasarı verir.\n\n· Tekrar Kullan: Alice, Kan Enerjisi dağılmadan önce bu beceriyi Kanın Zuhuru olarak tekrar kullanarak enerjinin bulunduğu yere ışınlanabilir.\n\n· Bekleme Süresi: Sv.1 12.0 · Sv.2 11.2 · Sv.3 10.4 · Sv.4 9.6 · Sv.5 8.8 · Sv.6 8.0\n· Taban Hasar: Sv.1 100 · Sv.2 120 · Sv.3 140 · Sv.4 160 · Sv.5 180 · Sv.6 200"
            ),
            ab(
                slot = "W",
                icon = "file:///android_asset/skills/alice_w.png",
                name = "Ölüm Valsi",
                tags = "Yavaşlatma · Alan Hasarı",
                cooldown = "BS: 4.0 · Beceri Can Çalması Oranı: 50%",
                description = "Alice ölümcül bir dans gerçekleştirerek yakınındaki rakiplere 350 (+130% Büyü Gücü) Büyü Hasarı verir ve onları 1 saniyeliğine 70% yavaşlatır.\n\nEğer Katliam Şöleni aktifse bu beceri ayrıca rakipleri tutuşturarak Katliam Şöleni hasarının 300% kadarı hasar verir ve aynı miktarda Can yeniler.\n\n· Taban Hasar: Sv.1 350 · Sv.2 390 · Sv.3 430 · Sv.4 470 · Sv.5 510 · Sv.6 550"
            ),
            ab(
                slot = "Ulti",
                icon = "file:///android_asset/skills/alice_ult.png",
                name = "Tahribat Tahtı",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "BS: 60.0 · Beceri Can Çalması Oranı: 50%",
                description = "Alice kendisini kanla sararak Kontrol Bağışıklığı ile 50% Hasar Azaltma kazanır ve kendisini 50% yavaşlatır.\n\nAradan 1.5 saniye geçtikten sonra yukarıdan inerek menzildeki tüm rakiplere 500 (+200% Büyü Gücü) (+20% Ekstra Can) Büyü Hasarı verir ve onları 1 saniyeliğine sabitler.\n\nAlice, Ultisinin odaklanma sürecinde Kanın Zuhuru haricinde hiçbir kahraman becerisi kullanamaz.\n\n· Bekleme Süresi: Sv.1 60.0 · Sv.2 55.0 · Sv.3 50.0\n· Taban Hasar: Sv.1 500 · Sv.2 600 · Sv.3 700"
            )
        ),
        "Tigreal" to listOf(
            ab(
                slot = "Pasif",
                icon = "file:///android_asset/skills/tigreal_pasif.png",
                name = "Korkusuz",
                tags = "Güçlendirme",
                cooldown = null,
                description = "Tigreal her Temel Saldırı hasarı aldığında 1 Korkusuz yükü kazanır. 4 yüke ulaştığında bu yükleri tüketerek bir sonraki Temel Saldırıyı engeller (kulelerden gelen saldırılar da dâhildir). Ayrıca her beceri kullandığında 1 Korkusuz yükü kazanır.\n\nMinyonlardan alınan hasar, Korkusuz yükü kazandırmaz veya tüketmez."
            ),
            ab(
                slot = "Q",
                icon = "file:///android_asset/skills/tigreal_q.png",
                name = "Saldırı Dalgası",
                tags = "Alan Hasarı · Yavaşlatma",
                cooldown = "BS: 7.0 · Mana Tüketimi: 45",
                description = "Tigreal çekiciyle yeri parçalayarak yelpaze şeklindeki bir alanda 3 kez patlayan bir şok dalgası gönderir. Her patlama isabet alan rakiplere 270 (+70% Fiziksel Saldırı) Fiziksel Hasar verir ve onları 1.5 saniyeliğine 20% / 40% / 60% yavaşlatır.\n\n· Bekleme Süresi: Sv.1 7.0 · Sv.2 6.4 · Sv.3 5.8 · Sv.4 5.2 · Sv.5 4.6 · Sv.6 4.0\n· Taban Hasar: Sv.1 270 · Sv.2 320 · Sv.3 370 · Sv.4 420 · Sv.5 470 · Sv.6 520"
            ),
            ab(
                slot = "W",
                icon = "file:///android_asset/skills/tigreal_w.png",
                name = "Kutsal Çekiç",
                tags = "Hücum · Kontrol",
                cooldown = "BS: 16.0 · Mana Tüketimi: 70",
                description = "Tigreal, kalkanıyla birlikte hedeflenen yöne hücum ederek önündeki rakipleri kendisiyle birlikte sürükler ve onlara (100% Fiziksel Saldırı) Fiziksel Hasar verir.\n\n· Tekrar Kullan: Tigreal, bu beceriyi 4 saniye içerisinde tekrar kullanabilir. Kullandığında önündeki rakiplere 280 (+60% Fiziksel Saldırı) Fiziksel Hasar verir ve onları 0.6 saniyeliğine havaya savurur.\n\n· Bekleme Süresi: Sv.1 16.0 · Sv.2 15.4 · Sv.3 14.8 · Sv.4 14.2 · Sv.5 13.6 · Sv.6 13.0\n· Havaya Savurma Hasarı: Sv.1 280 · Sv.2 300 · Sv.3 320 · Sv.4 340 · Sv.5 360 · Sv.6 380"
            ),
            ab(
                slot = "Ulti",
                icon = "file:///android_asset/skills/tigreal_ult.png",
                name = "İç Patlama",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "BS: 55.0 · Mana Tüketimi: 120",
                description = "Tigreal çekicinin gücüyle çevresindeki rakipleri kendi etrafında toplayarak onlara 600 (+130% Fiziksel Saldırı) Fiziksel Hasar verir ve 1.8 saniyeliğine sersemletir.\n\nOdaklanma sürecinin ilk yarısı kontrol etkileriyle bozulabilirken ikinci yarısı yalnızca Baskılama etkisiyle bozulabilir.\n\n· Bekleme Süresi: Sv.1 55.0 · Sv.2 50.0 · Sv.3 45.0\n· Beceri Maliyeti: Sv.1 120 · Sv.2 140 · Sv.3 160\n· Taban Hasar: Sv.1 600 · Sv.2 800 · Sv.3 1000"
            )
        ),
        "Akai" to listOf(
            ab(
                slot = "Pasif",
                icon = "file:///android_asset/skills/akai_pasif.png",
                name = "Tai Chi",
                tags = "Güçlendirme",
                cooldown = null,
                description = "Akai her beceri kullanımında 4 saniyeliğine 25 (+5% Can) kalkan kazanır.\n\nBecerileri hedeflere bir İşaret bırakır. İşaretli bir hedefe yapacağı bir sonraki Temel Saldırı ekstra 35 (+6% Can) Fiziksel Hasar verir."
            ),
            ab(
                slot = "Q",
                icon = "file:///android_asset/skills/akai_q.png",
                name = "Kafalama Dalış",
                tags = "Sıçrama · Kontrol",
                cooldown = "BS: 11.0 · Mana Tüketimi: 50",
                description = "Akai hedeflenen yöne atılarak yolu üzerindeki rakiplere 300 (+50% Fiziksel Saldırı) Fiziksel Hasar verir.\n\nBir rakip kahramana çarptığında onu 0.5 saniyeliğine havaya savurur ve joystick yönünde bir kez yuvarlanabilir.\n\nAkai, Panda Kasırgası esnasında Kafalama Dalış becerisini kullanarak konumunu hızla değiştirebilir.\n\n· Bekleme Süresi: Sv.1 11.0 · Sv.2 10.5 · Sv.3 10.0 · Sv.4 9.5 · Sv.5 9.0 · Sv.6 8.5\n· Beceri Maliyeti: Sv.1 50 · Sv.2 60 · Sv.3 70 · Sv.4 80 · Sv.5 90 · Sv.6 100\n· Taban Hasar: Sv.1 300 · Sv.2 320 · Sv.3 340 · Sv.4 360 · Sv.5 380 · Sv.6 400"
            ),
            ab(
                slot = "W",
                icon = "file:///android_asset/skills/akai_w.png",
                name = "Göbüş Darbesi",
                tags = "Alan Hasarı",
                cooldown = "BS: 7.0 · Mana Tüketimi: 50",
                description = "Akai göbeğini yere çarparak çevresindeki rakiplere 270 (+6% Can) Fiziksel Hasar verir ve onları 2 saniyeliğine 45% yavaşlatır.\n\n· Bekleme Süresi: Sv.1 7.0 · Sv.2 6.5 · Sv.3 6.0 · Sv.4 5.5 · Sv.5 5.0 · Sv.6 4.5\n· Beceri Maliyeti: Sv.1 50 · Sv.2 55 · Sv.3 60 · Sv.4 65 · Sv.5 70 · Sv.6 75\n· Taban Hasar: Sv.1 270 · Sv.2 300 · Sv.3 330 · Sv.4 360 · Sv.5 390 · Sv.6 420"
            ),
            ab(
                slot = "Ulti",
                icon = "file:///android_asset/skills/akai_ult.png",
                name = "Panda Kasırgası",
                tags = "Kontrol · Alan Hasarı",
                cooldown = "BS: 55.0 · Mana Tüketimi: 120",
                description = "Akai 4 saniye boyunca dönerek çevresindeki rakiplere sürekli olarak 100 (+50% Fiziksel Saldırı) Fiziksel Hasar verir ve onları geriye savurur. Geriye savrulan rakip kahramanlar, çarpıştıkları diğer rakip kahramanları da geriye savurur.\n\nAkai bu beceriyi kullandığında üzerindeki tüm zayıflatmaları kaldırır ve yavaşlatma bağışıklığı kazanır. Dönerken Hareket Hızı kademeli olarak 70% değerine çıkar.\n\nBu beceri yalnızca Baskılama etkileriyle bozulabilir.\n\n· Bekleme Süresi: Sv.1 55.0 · Sv.2 50.0 · Sv.3 45.0\n· Beceri Maliyeti: Sv.1 120 · Sv.2 140 · Sv.3 160\n· Vuruş Başına Hasar: Sv.1 100 · Sv.2 150 · Sv.3 200"
            )
        ),
        "Franco" to listOf(
            ab(
                slot = "Pasif",
                icon = "file:///android_asset/skills/franco_pasif.png",
                name = "Çorak Arazi Kuvveti",
                tags = "Güçlendirme",
                cooldown = null,
                description = "Franco 5 saniye boyunca hasar almazsa 10% Hareket Hızı kazanır, her saniye can değerinin 2% kadarını yeniler ve Çorak Güç yükü kazanmaya başlar (10 yükle sınırlıdır).\n\nFranco'nun bir sonraki becerisi tüm Çorak Güç yüklerini tüketerek hasarını 150% değerine kadar arttırır."
            ),
            ab(
                slot = "Q",
                icon = "file:///android_asset/skills/franco_q.png",
                name = "Demir Kanca",
                tags = "Kontrol · Hasar",
                cooldown = "BS: 14.0 · Mana Tüketimi: 95",
                description = "Franco hedeflenen yöne bir Demir Kanca fırlatır ve kancaya yakalanan ilk rakip birimini kendisine doğru çekerek 400 (+100% Fiziksel Saldırı) Fiziksel Hasar verir.\n\n· Bekleme Süresi: Sv.1 14.0 · Sv.2 13.2 · Sv.3 12.4 · Sv.4 11.6 · Sv.5 10.8 · Sv.6 10.0\n· Beceri Maliyeti: Sv.1 95 · Sv.2 105 · Sv.3 115 · Sv.4 125 · Sv.5 135 · Sv.6 145\n· Taban Hasar: Sv.1 400 · Sv.2 450 · Sv.3 500 · Sv.4 550 · Sv.5 600 · Sv.6 650"
            ),
            ab(
                slot = "W",
                icon = "file:///android_asset/skills/franco_w.png",
                name = "Öfke Sarsıntısı",
                tags = "Yavaşlatma",
                cooldown = "BS: 7.0 · Mana Tüketimi: 40",
                description = "Franco yere darbe indirerek yakındaki rakiplere 300 (+ kendi can değerinin 4% kadarı) Fiziksel Hasar verir ve onları 1.5 saniyeliğine 70% yavaşlatır.\n\n· Bekleme Süresi: Sv.1 7.0 · Sv.2 6.5 · Sv.3 6.0 · Sv.4 5.5 · Sv.5 5.0 · Sv.6 4.5\n· Beceri Maliyeti: Sv.1 40 · Sv.2 45 · Sv.3 50 · Sv.4 55 · Sv.5 60 · Sv.6 65\n· Taban Hasar: Sv.1 300 · Sv.2 330 · Sv.3 360 · Sv.4 390 · Sv.5 420 · Sv.6 450"
            ),
            ab(
                slot = "Ulti",
                icon = "file:///android_asset/skills/franco_ult.png",
                name = "Kanlı Av",
                tags = "Ani Hasar · Kontrol",
                cooldown = "BS: 62.0 · Mana Tüketimi: 110",
                description = "Franco, hedeflenen rakip kahramanı 1.8 saniyeliğine baskılayıp süre boyunca 6 darbe indirir ve bu darbelerin her biri 50 (+70% Fiziksel Saldırı) Fiziksel Hasar verir.\n\n· Bekleme Süresi: Sv.1 62.0 · Sv.2 55.0 · Sv.3 48.0\n· Beceri Maliyeti: Sv.1 110 · Sv.2 125 · Sv.3 140\n· Vuruş Başına Hasar: Sv.1 50 · Sv.2 60 · Sv.3 70"
            )
        )
    )

    private fun ab(slot: String, name: String, tags: String, cooldown: String?, description: String, icon: String? = null) =
        HeroAbility(slot = slot, name = name, tags = tags, cooldown = cooldown, description = description, icon = icon)

    private fun hero(name: String, role: HeroRole, lanes: List<String>) =
        Hero(
            name, role, lanes,
            imageUrl = heroImage(name),
            build = heroBuilds[name],
            abilities = heroAbilities[name].orEmpty()
        )

    val heroes: List<Hero> = listOf(
        hero("Aamon", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Akai", HeroRole.TANK, listOf("Dolaşım")),
        hero("Aldous", HeroRole.FIGHTER, listOf("EXP")),
        hero("Alice", HeroRole.TANK, listOf("EXP", "Orman")),
        hero("Alpha", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Alucard", HeroRole.FIGHTER, listOf("Orman")),
        hero("Angela", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Argus", HeroRole.FIGHTER, listOf("EXP")),
        hero("Arlott", HeroRole.FIGHTER, listOf("EXP")),
        hero("Atlas", HeroRole.TANK, listOf("Dolaşım")),
        hero("Aulus", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Aurora", HeroRole.MAGE, listOf("Orta")),
        hero("Badang", HeroRole.FIGHTER, listOf("EXP", "Dolaşım")),
        hero("Balmond", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Bane", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Barats", HeroRole.TANK, listOf("EXP")),
        hero("Baxia", HeroRole.TANK, listOf("Orman", "Dolaşım")),
        hero("Beatrix", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Belerick", HeroRole.TANK, listOf("Dolaşım")),
        hero("Benedetta", HeroRole.ASSASSIN, listOf("EXP")),
        hero("Brody", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Bruno", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Carmilla", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Cecilion", HeroRole.MAGE, listOf("Orta")),
        hero("Chang'e", HeroRole.MAGE, listOf("Orta")),
        hero("Chip", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Chou", HeroRole.FIGHTER, listOf("EXP", "Dolaşım")),
        hero("Cici", HeroRole.FIGHTER, listOf("EXP")),
        hero("Claude", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Clint", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Cyclops", HeroRole.MAGE, listOf("Orta")),
        hero("Diggie", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Dori", HeroRole.MAGE, listOf("Orta")),
        hero("Dyrroth", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Edith", HeroRole.TANK, listOf("EXP")),
        hero("Esmeralda", HeroRole.TANK, listOf("EXP")),
        hero("Estes", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Eudora", HeroRole.MAGE, listOf("Orta")),
        hero("Fanny", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Faramis", HeroRole.SUPPORT, listOf("Orta", "Dolaşım")),
        hero("Floryn", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Franco", HeroRole.TANK, listOf("Dolaşım")),
        hero("Fredrinn", HeroRole.FIGHTER, listOf("Orman")),
        hero("Freya", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Gatotkaca", HeroRole.TANK, listOf("EXP", "Dolaşım")),
        hero("Gloo", HeroRole.TANK, listOf("EXP", "Dolaşım")),
        hero("Gord", HeroRole.MAGE, listOf("Orta")),
        hero("Granger", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Grock", HeroRole.TANK, listOf("Dolaşım")),
        hero("Guinevere", HeroRole.FIGHTER, listOf("EXP")),
        hero("Gusion", HeroRole.ASSASSIN, listOf("Orta", "Orman")),
        hero("Hanabi", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Hanzo", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Harith", HeroRole.MAGE, listOf("Altın")),
        hero("Harley", HeroRole.ASSASSIN, listOf("Orta", "Orman")),
        hero("Hayabusa", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Helcurt", HeroRole.ASSASSIN, listOf("Orman", "Dolaşım")),
        hero("Hilda", HeroRole.FIGHTER, listOf("EXP", "Dolaşım")),
        hero("Hirara", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Hylos", HeroRole.TANK, listOf("Dolaşım")),
        hero("Irithel", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Ixia", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Jawhead", HeroRole.FIGHTER, listOf("EXP", "Dolaşım")),
        hero("Johnson", HeroRole.TANK, listOf("Dolaşım")),
        hero("Joy", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Julian", HeroRole.ASSASSIN, listOf("EXP", "Orman")),
        hero("Kadita", HeroRole.MAGE, listOf("Orta")),
        hero("Kagura", HeroRole.MAGE, listOf("Orta")),
        hero("Kaja", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Kalea", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Karina", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Karrie", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Khaleed", HeroRole.FIGHTER, listOf("EXP", "Dolaşım")),
        hero("Khufra", HeroRole.TANK, listOf("Dolaşım")),
        hero("Kimmy", HeroRole.MARKSMAN, listOf("Altın", "Orta")),
        hero("Lancelot", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Lapu-Lapu", HeroRole.FIGHTER, listOf("EXP")),
        hero("Layla", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Leomord", HeroRole.FIGHTER, listOf("Orman")),
        hero("Lesley", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Ling", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Lolita", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Lukas", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Lunox", HeroRole.MAGE, listOf("Orta")),
        hero("Luo Yi", HeroRole.MAGE, listOf("Orta")),
        hero("Lylia", HeroRole.MAGE, listOf("Orta")),
        hero("Marcel", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Martis", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Masha", HeroRole.FIGHTER, listOf("EXP")),
        hero("Mathilda", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Melissa", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Minotaur", HeroRole.TANK, listOf("Dolaşım")),
        hero("Minsitthar", HeroRole.FIGHTER, listOf("EXP")),
        hero("Miya", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Moskov", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Nana", HeroRole.MAGE, listOf("Orta")),
        hero("Natalia", HeroRole.ASSASSIN, listOf("Orman", "Dolaşım")),
        hero("Natan", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Nolan", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Novaria", HeroRole.MAGE, listOf("Orta")),
        hero("Obsidia", HeroRole.MARKSMAN, listOf("Altın")),
        hero("Odette", HeroRole.MAGE, listOf("Orta")),
        hero("Paquito", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Pharsa", HeroRole.MAGE, listOf("Orta")),
        hero("Phoveus", HeroRole.FIGHTER, listOf("EXP")),
        hero("Popol and Kupa", HeroRole.MARKSMAN, listOf("Altın", "Orman")),
        hero("Rafaela", HeroRole.SUPPORT, listOf("Dolaşım")),
        hero("Roger", HeroRole.FIGHTER, listOf("Orman")),
        hero("Ruby", HeroRole.FIGHTER, listOf("EXP")),
        hero("Saber", HeroRole.ASSASSIN, listOf("Orman", "Dolaşım")),
        hero("Selena", HeroRole.ASSASSIN, listOf("Orta")),
        hero("Silvanna", HeroRole.FIGHTER, listOf("EXP")),
        hero("Sora", HeroRole.FIGHTER, listOf("EXP")),
        hero("Sun", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Suyou", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Terizla", HeroRole.FIGHTER, listOf("EXP")),
        hero("Thamuz", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Tigreal", HeroRole.TANK, listOf("Dolaşım")),
        hero("Uranus", HeroRole.TANK, listOf("EXP")),
        hero("Vale", HeroRole.MAGE, listOf("Orta")),
        hero("Valentina", HeroRole.MAGE, listOf("Orta")),
        hero("Valir", HeroRole.MAGE, listOf("Orta")),
        hero("Vexana", HeroRole.MAGE, listOf("Orta")),
        hero("Wanwan", HeroRole.MARKSMAN, listOf("Altın")),
        hero("X.Borg", HeroRole.FIGHTER, listOf("EXP")),
        hero("Xavier", HeroRole.MAGE, listOf("Orta")),
        hero("Yi Sun-shin", HeroRole.ASSASSIN, listOf("Orman")),
        hero("Yin", HeroRole.FIGHTER, listOf("EXP", "Orman")),
        hero("Yu Zhong", HeroRole.FIGHTER, listOf("EXP")),
        hero("Yve", HeroRole.MAGE, listOf("Orta")),
        hero("Zetian", HeroRole.MAGE, listOf("Orta")),
        hero("Zhask", HeroRole.MAGE, listOf("Orta")),
        hero("Zhuxin", HeroRole.MAGE, listOf("Orta")),
        hero("Zilong", HeroRole.FIGHTER, listOf("EXP"))
    )

    private fun item(name: String, category: String, effect: String) =
        Item(name, category, activeDesc = effect)

    /**
     * Ekran görüntüsünden girilen item. "Aktif" kartı: fiyat + statlar, varsa aktif beceri.
     * "Pasif" kartı: eşsiz pasifler. İkon assets/items altından okunur.
     */
    /** Her cümlenin başına "·" koyar. Boş satırları korur. */
    private fun bullets(text: String): String =
        text.split("\n").joinToString("\n") { line ->
            Regex("(?<=[.!?])\\s+").split(line.trim())
                .filter { it.isNotBlank() }
                .joinToString(" ") { "· $it" }
        }

    private fun gear(
        name: String,
        category: String,
        icon: String,
        price: Int,
        stats: List<String>,
        passive: String = "Eşsiz pasif yok",
        active: String = ""
    ): Item {
        val statLines = ("Fiyat: $price altın\n\n" + stats.joinToString("\n")).trimEnd()
        return Item(
            name = name,
            category = category,
            imageUrl = "file:///android_asset/items/$icon.png",
            activeDesc = if (active.isEmpty()) statLines else "$statLines\n\n${bullets(active)}",
            passiveDesc = bullets(passive)
        )
    }

    private fun saldiri(
        name: String,
        icon: String,
        price: Int,
        stats: List<String>,
        passive: String = "Eşsiz pasif yok",
        active: String = ""
    ) = gear(name, "Saldırı", icon, price, stats, passive, active)

    private fun buyu(
        name: String,
        icon: String,
        price: Int,
        stats: List<String>,
        passive: String = "Eşsiz pasif yok",
        active: String = ""
    ) = gear(name, "Büyü", icon, price, stats, passive, active)

    // Sadece ana itemler. Alt (bileşen) itemler ve ekran görüntüsünde net okunmayan açıklamalar çıkarıldı.
    /** Savaş büyüsü: kategori "Büyüler", bekleme süresi aktif kartında, etiket en üstte. */
    private fun spell(
        name: String,
        icon: String,
        cooldown: Int,
        tag: String,
        active: String,
        passive: String = "Pasif yok"
    ) = Item(
        name = name,
        category = "Büyüler",
        imageUrl = "file:///android_asset/items/$icon.png",
        activeDesc = "$tag\n\nBekleme süresi: $cooldown sn\n\n${bullets(active)}",
        passiveDesc = bullets(passive)
    )

    val items: List<Item> = listOf(
        // Saldırı (ekran görüntülerinden: fiyat, özellikler, aktif ve eşsiz pasifler)
        saldiri("Kaotik Silah", "kaotik_silah", 2120,
            listOf("+40 Fiziksel Saldırı", "+20% Saldırı Hızı"),
            passive = "Eşsiz Pasif - Zırh Savar: Fiziksel Zırh Delmeyi 30% arttırır.\n\n" +
                "Eşsiz Pasif - Kaotik Enerji: Temel Saldırı menzilini 12% arttırır ve bir hedefe vurmak 0.5 saniyeliğine 10% Hareket Hızı kazandırır."),
        saldiri("Ulu Ejder Mızrağı", "ulu_ejder_mizragi", 2140,
            listOf("+70 Fiziksel Saldırı", "+10% BS Düşürme", "+20% Kritik Şansı"),
            passive = "Eşsiz Pasif - Yüce Savaşçı: Ulti kullanmak 7.5 saniyeliğine 30% Hareket Hızı kazandırır. Bu etkinin 15 saniye bekleme süresi vardır."),
        saldiri("Atlantis Kargısı", "atlantis_kargisi", 2050,
            listOf("+80 Fiziksel Saldırı", "+20% Saldırı Hızı"),
            passive = "Eşsiz Pasif - Can Laneti: Hasar verilen hedefin üzerindeki mevcut Kalkan ve Can Yenileme etkilerini 3 saniyeliğine 60% seviyesine düşürür.\n\n" +
                "Eşsiz Pasif - Ceza: Ekstra Canı seninkinden yüksek olan rakip kahramanlara verilen hasarı 8% arttırır."),
        saldiri("Midas'ın Kılıcı", "midas_in_kilici", 2030,
            listOf("+30 Fiziksel Saldırı", "+20% Saldırı Hızı", "+10% Can Çalma"),
            passive = "Eşsiz Pasif - Ejder Pulu: Sahip olunan her 4 ekstra Fiziksel Saldırı, Hibrit Savunmayı 1 arttırır (50 ile sınırlıdır ve Ana Rolü Savaşçı olmayan kahramanlarda bu etki yarıya düşer).\n\n" +
                "Eşsiz Pasif - Hayat Çizgisi: Canı 30% altına düşürecek bir hasar alındığında (120*Kahraman Seviyesi) kalkan ve 3 saniye içerisinde hızla azalan ekstra 50% Hareket Hızı kazandırır. Bu etkinin 60 saniye bekleme süresi vardır."),
        saldiri("Avcı Darbesi", "avci_darbesi", 2010,
            listOf("+80 Fiziksel Saldırı", "+10% BS Düşürme", "+15 Fiziksel Zırh Delme"),
            passive = "Eşsiz Pasif - Süratli Yargı: Bir rakip kahramana veya orman canavarına art arda 5 defa hasar vermek ekstra 50% Hareket Hızı kazandırır. Hareket Hızı artışı 3 saniye içerisinde azalır ve bu etkinin 8 saniye bekleme süresi vardır."),
        saldiri("Umutsuzluk Kılıcı", "umutsuzluk_kilici", 3010,
            listOf("+160 Fiziksel Saldırı", "+5% Hareket Hızı"),
            passive = "Eşsiz Pasif - Umutsuzluk: Canı %50 altındaki minyon olmayan rakiplere hasar vermek Fiziksel Saldırıyı 2 saniyeliğine %25 arttırır (hasar verilmeden önce etkili olur)."),
        saldiri("Yedi Deniz'in Kılıcı", "yedi_deniz_in_kilici", 1950,
            listOf("+70 Fiziksel Saldırı", "+250 Can", "+15 Fiziksel Zırh Delme"),
            passive = "Eşsiz Pasif - Pusu: 5 saniye boyunca hasar alınmazsa veya verilmezse (minyonlar veya orman canavarları hariç) bir sonraki Temel Saldırı gelişerek ek 160 (+40% Toplam Fiziksel Saldırı) Fiziksel Hasar verir ve hedefi 1.5 saniyeliğine 40% yavaşlatır."),
        saldiri("Fırtına", "firtina", 1880,
            listOf("+35% Saldırı Hızı", "+20% Kritik Şansı", "+20 Hareket Hızı"),
            passive = "Eşsiz Pasif - Tayfun: Her 5-2 saniyede bir (her Temel Saldırıda bu süre 0.2 saniye azalır), sonraki Temel Saldırı en fazla 3 rakip birime sekip 150-362 Büyü Hasarı verir (bu hasar kritik olabilir ve minyonlara 200% vurur)."),
        saldiri("Bitmeyen Savaş", "bitmeyen_savas", 2330,
            listOf("+60 Fiziksel Saldırı", "+250 Can", "+10% BS Düşürme", "+5% Hareket Hızı", "+5 Mana Yenileme"),
            passive = "Eşsiz Pasif - İlahi Adalet: Bir beceri kullandıktan sonraki 3 saniye içinde yapılan ilk Temel Saldırı ekstra (60% Toplam Fiziksel Saldırı) Gerçek Hasar verir ve 80 (+40% Toplam Fiziksel Saldırı) Can yeniler (Bekleme Süresi: 1.5 saniye)."),
        saldiri("Vahşi Savaşçının Öfkesi", "vahsi_savascinin_ofkesi", 2390,
            listOf("+60 Fiziksel Saldırı", "+25% Kritik Şansı", "+30% Kritik Hasar"),
            passive = "Eşsiz Pasif - Mukadderat: Temel Saldırılar kritik vurduğunda, bu hasarın %12 kadarı ekstra Gerçek Hasar verir. (Rakibin üzerindeki hasar azaltma görmezden gelinir.)"),
        saldiri("Haas'ın Pençeleri", "haas_in_penceleri", 2020,
            listOf("+40 Fiziksel Saldırı", "+15% Saldırı Hızı", "+20% Kritik Şansı", "+20% Can Çalma"),
            passive = "Eşsiz Pasif - Çılgınlık: Kritik hasar vermek 2 saniyeliğine %20 Saldırı Hızı kazandırır."),
        saldiri("Korkunç Silah", "korkunc_silah", 2060,
            listOf("+60 Fiziksel Saldırı"),
            passive = "Eşsiz Pasif - Zırh Savar: Fiziksel Zırh Delmeyi 30% arttırır.\n\n" +
                "Eşsiz Pasif - Delici: Rakibin sahip olduğu her Fiziksel Savunma, o rakibe saldırırken sahip olunan Fiziksel Zırh Delmeyi %0.1 arttırır. Bu etki %30 ile sınırlıdır."),
        saldiri("Kış Tacı", "kis_taci", 1910,
            listOf("+45 Uyarlanabilir Saldırı", "+400 Can", "+5% BS Düşürme"),
            active = "Aktif Beceri - Dondur: Kahramanı 2 saniye boyunca dondurup hedef alınamaz yapar ve hasar bağışıklığı kazandırır (100 saniye bekleme süresi vardır). Donmuş hâldeyken hareket edilemez veya beceri kullanılamaz ancak kullanımda olan beceriler de kesintiye uğramaz."),
        saldiri("Fâni Zaman", "fani_zaman", 2050,
            listOf("+30 Uyarlanabilir Saldırı", "+600 Can", "+15% BS Düşürme"),
            passive = "Eşsiz Pasif - Zaman Akıntısı: Kahraman öldürmek veya asist almak Ultinin mevcut bekleme süresini 30% azaltır."),
        saldiri("Gök Kıran", "gok_kiran", 1500,
            listOf("+60 Uyarlanabilir Saldırı", "+15 Hareket Hızı"),
            passive = "Eşsiz Pasif - İdam: Hasar verilen rakip kahramanın Canı %4 değerinin altındaysa onu anında infaz eder. Her skor alındığında 10 İdam yükü kazanılır ve her ölümden sonra yüklerin %30 kadarı kaybedilir. Her İdam yükü, infaz etkisinin Can değeri eşiğini %0.1 arttırır. İdam yükü en fazla 80 olabilir."),
        saldiri("Kinci Balta", "kinci_balta", 2100,
            listOf("+35 Fiziksel Saldırı", "+400 Can", "+10% BS Düşürme", "+8% Hibrit Can Çalma"),
            passive = "Eşsiz Pasif - Savaş Ruhu: Hasar vermek 4 saniye boyunca her saniye ekstra 12 Fiziksel Saldırı kazandırır (6 yükle sınırlıdır). Tam yüke ulaşıldığında verilen hasara oranla ekstra %10 Gerçek Hasar verir (rakibin üzerindeki hasar azaltmayı görmezden gelir)."),
        saldiri("Doğa Rüzgârı", "doga_ruzgari", 1910,
            listOf("+30 Fiziksel Saldırı", "+20% Saldırı Hızı", "+10% Can Çalma"),
            active = "Aktif Beceri - Rüzgâr Ezgisi: 2 saniyeliğine tüm Fiziksel Hasarlara karşı bağışıklık kazandırır. (Ana Rolü Nişancı olmayan kahramanlarda bağışıklık süresi yarıya düşer.) Bu etkinin 90 saniye bekleme süresi vardır."),
        saldiri("Altın Asa", "altin_asa", 2000,
            listOf("+55 Fiziksel Saldırı", "+15% Saldırı Hızı"),
            passive = "Eşsiz Pasif - Sürat: Sahip olunan her %1 Kritik Şansı, kahramana ekstra %1 Saldırı Hızı kazandırır.\n\n" +
                "Eşsiz Pasif - Sonsuz Saldırı: Kritik olmayan her 2 Temel Saldırıdan sonraki ilk Temel Saldırı ekstra %80 Saldırı Hızı kazanır (Saldırı Hızı üst limiti %500 değerine yükseltilir) ve Saldırı Etkilerini fazladan 2 kez tetikler."),
        saldiri("Bozulma Tırpanı", "bozulma_tirpani", 2050,
            listOf("+30 Fiziksel Saldırı", "+5% Hareket Hızı", "+30% Saldırı Hızı"),
            passive = "Eşsiz Pasif - Yozlaşım: Temel Saldırılar ekstra 80 Fiziksel Hasar kazanır ve hedefi 1.5 saniyeliğine %8 yavaşlatır (menzilli Temel Saldırılar için yarıya iner). Bu etki 5 yükle sınırlıdır.\n\n" +
                "Eşsiz Pasif - Dürtü: Temel Saldırılar 3 saniyeliğine ekstra %6 Saldırı Hızı kazandırır. Bu etki 5 yüke kadar birikebilir."),
        saldiri("Canavar Avcısı Kılıcı", "canavar_avcisi_kilici", 2180,
            listOf("+35 Fiziksel Saldırı", "+20% Saldırı Hızı"),
            passive = "Eşsiz Pasif - Kan İştahı: Temel Saldırılar hedefin Mevcut Canının %8 kadarı ekstra Fiziksel Hasar verir (minyonlara en fazla 60 hasar verir).\n\n" +
                "Eşsiz Pasif - Yiyip Bitirme: Her Temel Saldırı 10(+4*Kahraman Seviyesi) Can yeniler. Bu etki minyonlar üzerinde yarıya düşer."),

        // Büyü
        buyu("Dilek Feneri", "dilek_feneri", 2250,
            listOf("+75 Büyü Gücü", "+400 Mana", "+10% BS Düşürme"),
            passive = "Eşsiz Pasif - Kelebek Tanrıçası: Bir rakip kahramana her 900 Büyü Hasarı verildiğinde (rakibin üzerindeki hasar azaltma görmezden gelinir) bir Kelebek Tanrıçası saldırıya geçer ve hedefin Mevcut Canının 8% kadarı Büyü Hasarı verir."),
        buyu("Vaha Matarası", "vaha_matarasi", 1850,
            listOf("+60 Büyü Gücü", "+300 Can", "+10% BS Düşürme", "Eşsiz Özellik: +12% Şifa Etkisi"),
            passive = "Eşsiz Pasif - Kutsama: Can basılan veya kalkan verilen bir dost kahramanın Canı 35% altındaysa veya 3 saniye içerisinde 35% altına düşerse o dost kahraman 3 saniyeliğine (100*Kahraman Seviyesi) kalkan kazanır. Bu etki tetiklendiğinde, kullanıcının becerilerinin bekleme…"),
        buyu("Akıllı Asa", "akilli_asa", 2000,
            listOf("+75 Büyü Gücü", "+5% Hareket Hızı", "Eşsiz Özellik: +10 Büyü Nüfuzu"),
            passive = "Eşsiz Pasif - Büyü: Büyü Hasarı verilen rakibin Büyü Direncini 2 saniyeliğine 2.5(+0.5*Kahraman Seviyesi) azaltır. Bu etki 3 yükle sınırlıdır."),
        buyu("Yıldırım Copu", "yildirim_copu", 2250,
            listOf("+75 Büyü Gücü", "+400 Mana", "+10% BS Düşürme"),
            passive = "Eşsiz Pasif - Yankı: Her 6 saniyede bir yapılan beceri kullanımı yankılanarak menzildeki tüm rakiplere ekstra 255 (+85% Toplam Büyü Gücü) Büyü Hasarı verir."),
        buyu("Kan Kanatları", "kan_kanatlari", 2100,
            listOf("+90 Büyü Gücü"),
            passive = "Eşsiz Pasif - Muhafız: 800 (+100% Toplam Büyü Gücü) kalkan kazandırır ve bu kalkan hasar aldıktan 20 saniye sonra kendini yeniler. Kalkan kırılmadığı sürece 30 Hareket Hızı, kırıldıktan sonra ise 1 saniyeliğine 150 Hareket Hızı kazandırır."),
        buyu("Starlium Tırpanı", "starlium_tirpani", 2120,
            listOf("+75 Büyü Gücü", "+10% BS Düşürme", "+8% Hibrit Can Çalma", "+6 Mana Yenileme"),
            passive = "Eşsiz Pasif - Kriz: Bir beceri kullandıktan sonraki 3 saniye içinde yapılan ilk Temel Saldırı ekstra 90 (+60% Toplam Büyü Gücü) Gerçek Hasar verir ve hedefin Hareket Hızını 1.5 saniyeliğine 15% azaltır (Bekleme Süresi: 1.5 saniye)."),
        buyu("Parlayan Asa", "parlayan_asa", 2050,
            listOf("+60 Büyü Gücü", "+300 Can", "+5% Hareket Hızı"),
            passive = "Eşsiz Pasif - Yakma: Büyü Hasarı vermek hedefleri 3 saniye boyunca yakar ve aynı zamanda her saniye hedefin Maksimum Canının 1% kadarı ekstra Büyü Hasarı verir.\nEşsiz Pasif - Can Laneti: Hasar verilen hedefin üzerindeki mevcut Kalkan ve Can Yenileme etkilerini 3…"),
        buyu("Buz Kraliçesinin Değneği", "buz_kralicesinin_degnegi", 2040,
            listOf("+60 Büyü Gücü", "+10% Beceri Can Çalması", "+300 Can", "+7% Hareket Hızı"),
            passive = "Eşsiz Pasif - Buz Bağı: Bir rakip kahramana becerilerle vurmak onu 2 saniyeliğine 10% yavaşlatır (3 yükle sınırlıdır). Bu etkinin 0.4 saniye bekleme süresi vardır."),
        buyu("Konsantre Enerji", "konsantre_enerji", 2020,
            listOf("+75 Büyü Gücü", "+400 Can", "Eşsiz Özellik: +20% Hibrit Can Çalma"),
            passive = "Eşsiz Pasif - Öfkeli Dolum: Büyü Hasarı verdikten sonra Büyü Gücünü 5 arttırır (bu etki 6 yüke kadar birikebilir ve her saniye 0.4 yük kazanılır). Tam yüke ulaşıldığında kahramanın Büyü Hasarını 5 saniyeliğine 12% arttırır."),
        buyu("Kutsal Kristal", "kutsal_kristal", 3000,
            listOf("+165 Büyü Gücü"),
            passive = "Eşsiz Pasif - Gizem: Ekstra 21-35% Büyü Gücü kazandırır (seviyeyle orantılıdır)."),
        buyu("Adalet Kılıcı", "adalet_kilici", 1970,
            listOf("+60 Büyü Gücü", "Eşsiz Özellik: +40% Büyü Nüfuzu"),
            passive = "Eşsiz Pasif - Büyü Bozucu: Rakibin sahip olduğu her Büyü Direnci, o rakibe saldırırken sahip olunan Büyü Nüfuzunu 0.1% arttırır. Bu etki 20% ile sınırlıdır."),
        buyu("Kader Saati", "kader_saati", 2030,
            listOf("+45 Büyü Gücü", "+400 Can", "+400 Mana", "+10% BS Düşürme"),
            passive = "Eşsiz Pasif - Kader: Rakip kahramanlara Büyü Hasarı vermek 5 saniyeliğine 4.5(+0.5*Kahraman Seviyesi) Hibrit Savunma kazandırır. (Bu etki 6 yüke kadar birikebilir ve her 0.4 saniyede 1 yük kazanılır.)\nEşsiz Pasif - Hediye: Can 50% altına düştüğünde sonraki 3 saniye içerisinde 15% Can yeniler. Mana 50% altına düştüğünde sonraki 3 saniye içerisinde 15% Mana yeniler. Bekleme süresi: 60 saniye."),
        buyu("Cennet Tüyü", "cennet_tuyu", 2030,
            listOf("+60 Büyü Gücü", "+20% Saldırı Hızı", "+10% Can Çalma", "+5% BS Düşürme"),
            passive = "Eşsiz Pasif - Çarpma: Her Temel Saldırı ekstra 50 (+30% Toplam Büyü Gücü) Büyü Hasarı verir.\nEşsiz Pasif - Dürtü: Temel Saldırılar 3 saniyeliğine ekstra 6% Saldırı Hızı kazandırır. Bu etki 5 yüke kadar birikebilir."),
        buyu("Büyülü Tılsım", "buyulu_tilsim", 2070,
            listOf("+75 Büyü Gücü", "+300 Can", "+15% BS Düşürme"),
            passive = "Eşsiz Pasif - Mana Baharı: Her 10 saniyede bir Maksimum Mana'nın 15% kadarını yeniler.\nEşsiz Pasif - Büyü Ustalığı: Maksimum Bekleme Süresi Düşürme limitini 5% arttırır."),

        // Savunma
        gear("Antik Zırh", "Savunma", "antik_zirh", 2170,
            listOf("+920 Can", "+40 Fiziksel Savunma", "+4 Can Yenileme"),
            passive = "Eşsiz Pasif - Yıldırma: Beceri hasarı alındığında saldırganın Fiziksel Hasarını 2 saniyeliğine 8% azaltır (bu etki 3 defaya kadar birikebilir)."),
        gear("Parlak Zırh", "Savunma", "parlak_zirh", 1880,
            listOf("+950 Can", "+40 Büyü Direnci", "+12 Can Yenileme"),
            passive = "Eşsiz Pasif - İlahi Kutsama: Büyü Hasarı almak 5 saniyeliğine 5(+1*Kahraman Seviyesi) Büyü Direnci sağlar. Bu etki 6 yükle sınırlıdır (her 0.4 saniyede bir 1 yük kazanılabilir)."),
        gear("Azapdar Omuzluğu", "Savunma", "azapdar_omuzlugu", 2100,
            listOf("+900 Can", "+40 Fiziksel Savunma"),
            passive = "Eşsiz Pasif - Azapdar: Hasar almak, saldırganın Saldırı Hızını ve Saldırı Hızı sınırını 2 saniyeliğine 80% seviyesine düşürür.\nEşsiz Pasif - Kefaret: Alınan hasar Canı 30% altına düşürdüğünde, sonraki 2 saniye boyunca Maksimum Canın 20% kadarını yeniler. Bu etki 60 saniye bekleme süresine sahiptir."),
        gear("Vahşi Güç Zırhı", "Savunma", "vahsi_guc_zirhi", 2070,
            listOf("+800 Can", "+20 Fiziksel Savunma", "+10% BS Düşürme"),
            passive = "Eşsiz Pasif - Hayvan Gücü: Hasar verdikten sonraki 4 saniye boyunca her saniye 1 yük kazanılır (6 yükle sınırlıdır). Her yük 8 Uyarlanabilir Saldırı ve 2% Hareket Hızı sağlar. Tam yüke ulaşıldığında ekstra 25% Kontrol Süresi Azaltma kazanılır."),
        gear("Ölümsüzlük", "Savunma", "olumsuzluk", 2120,
            listOf("+850 Can", "+15 Fiziksel Savunma"),
            passive = "Eşsiz Pasif - Ölümsüz: Öldükten 2.5 saniye sonra 16% Can ve 150(+70*Kahraman Seviyesi) hasar emebilen bir kalkan ile diriltir. Kalkan 3 saniye sürer. Bu etkinin 210 saniyelik bir bekleme süresi vardır."),
        gear("Ayaz", "Savunma", "ayaz", 2010,
            listOf("+40 Fiziksel Savunma", "+40 Büyü Direnci", "+5% Hareket Hızı"),
            passive = "Eşsiz Pasif - Hisar Kalkanı: 5 birim içerisindeki her rakip kahraman başına 8 Fiziksel Savunma ve Büyü Direnci kazandırır. Bu etki 40 ile sınırlıdır.\nEşsiz Pasif - Can Laneti: 5 birim yakındaki rakiplerin kalkanını ve Can Yenilemesini 1 saniye boyunca normalin 60% kadarına düşürür."),
        gear("Valkür'ün Kalkanı", "Savunma", "valkurun_kalkani", 2150,
            listOf("+900 Can", "+48 Büyü Direnci", "+2 Can Yenileme"),
            passive = "Eşsiz Pasif - Kalkan: Rakip kahramanların becerilerinden ya da Temel Saldırılarından Büyü Hasarı alındıktan sonra tetiklenir ve 3 saniye boyunca alınan Büyü Hasarını 25% azaltır (bu etkiyi tetikleyen hasar da dâhil). Savaştan 5 saniye ayrı kalındığında bu etki yeniden kazanılır."),
        gear("Kâhin", "Savunma", "kahin", 1860,
            listOf("+850 Can", "+20 Fiziksel Savunma", "+20 Büyü Direnci", "+10% BS Düşürme"),
            passive = "Eşsiz Pasif - Kutsama: Alınan Kalkan ve Can Yenileme etkilerini 25% arttırır."),
        gear("Gardiyan Miğferi", "Savunma", "gardiyan_miferi", 2500,
            listOf("+1800 Can", "+20 Can Yenileme"),
            passive = "Eşsiz Pasif - Kurtarma: Savaştan 5 saniye uzak kaldıktan sonra her saniye (2.5% Maksimum Can) Can yeniler.\nEşsiz Pasif - Koruyucu: Tek seferde 500 üzerinde hasar alındığında, bu miktarı aşan hasarın 30 (+0.3% Maksimum Can)% kadarı Can yenilenir."),
        gear("Lanetli Miğfer", "Savunma", "lanetli_migfer", 1910,
            listOf("+1200 Can", "+20 Büyü Direnci"),
            passive = "Eşsiz Pasif - Kızgın Ruh: Yakındaki rakiplere her saniye (1.2% Maksimum Can) Büyü Hasarı verir. Orman canavarları ve minyonlar bundan 125(+15*Kahraman Seviyesi)% daha fazla hasar alır.\nEşsiz Pasif - Lanet: Kızgın Ruh ile hasar vermek hedefin Hibrit Savunmasını 3 saniyeliğine 3 azaltır. Bu etki 3 defaya kadar birikebilir."),
        gear("Gök Gürültüsü Kemeri", "Savunma", "gok_gurultusu_kemeri", 1820,
            emptyList(),
            passive = "Eşsiz Pasif - Yıldırım Oku: Her 4 saniyede bir yapılan ilk Temel Saldırı, hedefe ve hedefin etrafındaki rakiplere fazladan 50 (+100% Ekstra Fiziksel Savunma) (+100% Ekstra Büyü Direnci) Gerçek Hasar verir ve onları kısa süreliğine %99 yavaşlatır. Bu saldırı bir rakip kahramana her isabet ettiğinde Hibrit Savunma kalıcı olarak 1 artar. Nişancılar, Büyücüler ve Suikastçılar bu etkilerin yalnızca 50% kadarından faydalanabilir."),
        gear("Kıyamet Kanatları", "Savunma", "kiyamet_kanatlari", 2250,
            listOf("+10% Beceri Can Çalması"),
            passive = "Eşsiz Pasif - İblisin Uyanışı: Can 40% altına düştüğünde 3 saniyeliğine 30% Hasar Azaltma kazandırır ve tüm becerilerin bekleme süresini 2 saniye azaltır. Bu etkinin 60 saniyelik bir bekleme süresi vardır.\nEşsiz Pasif - Meydan Okuma: Kaybedilen her 1% Can başına 0.25% Hasar Artışı kazanılır. Bu etki 15% ile sınırlıdır."),
        gear("Yansıma Zırhı", "Savunma", "yansima_zirhi", 1910,
            listOf("+80 Fiziksel Savunma", "Eşsiz Özellik: +20% Kritik Hasar Azaltma"),
            passive = "Eşsiz Pasif - Kılıç Zırhı: Temel Saldırı hasarı alındığında, saldırgandan gelecek hasarın 30 (+2% Toplam Fiziksel Savunma)% kadarını Fiziksel Hasar olarak o rakibe geri yansıtır (Hasar Azaltmadan önce hesaplanır) ve onu 1 saniyeliğine 15% yavaşlatır."),

        // Hareket
        gear("İblis Botu", "Hareket", "iblis_botu", 720,
            listOf("+40 Hareket Hızı", "+10 Mana Yenileme"),
            passive = "Eşsiz Pasif - Mistisizm: Rakip Minyon kesmek veya Minyon Asisti almak 4% Mana yeniler. (Hasar verdiğin minyon 2 saniye içerisinde ölürse Minyon Asisti sayılır)."),
        gear("Sürat Botu", "Hareket", "surat_botu", 720,
            listOf("+55 Hareket Hızı", "+35% Yavaşlatma Azaltma", "+12 Can Yenileme")),
        gear("Hız Botu", "Hareket", "hiz_botu", 720,
            listOf("+40 Hareket Hızı", "+15% Saldırı Hızı")),
        gear("Efsunlu Bot", "Hareket", "efsunlu_bot", 720,
            listOf("+40 Hareket Hızı", "+15 Büyü Gücü", "+10 Büyü Nüfuzu")),
        gear("Sihirli Bot", "Hareket", "sihirli_bot", 720,
            listOf("+40 Hareket Hızı", "+10% BS Düşürme", "+150 Can")),
        gear("Direnç Botu", "Hareket", "direnc_botu", 720,
            listOf("+40 Hareket Hızı", "+18 Büyü Direnci"),
            passive = "Eşsiz Pasif - Dayanıklılık: Kitle Kontrol ve Yavaşlatma Süresini 25% azaltır."),
        gear("Savaşçı Botu", "Hareket", "savasci_botu", 720,
            listOf("+40 Hareket Hızı", "+18 Fiziksel Savunma"),
            passive = "Eşsiz Pasif - Cesaret: Fiziksel Hasar alındığında 3 saniyeliğine ekstra 4 Fiziksel Savunma kazandırır (20 ile sınırlıdır)."),
        spell("İnfaz", "infaz", 90, "Düşük Can Katili",
            "Hedeflenen rakip kahramana 100 (+10*Kahraman Seviyesi) + hedefin Kaybettiği Canının 13% kadar Gerçek Hasar verir. Bu hasar kalkan etkilerini yok sayar. Eğer hedef İnfaz ile öldürülürse bu büyünün bekleme süresi 40% azalır."),
        spell("Varış", "varis", 75, "Uzun Menzilli Destek",
            "3 saniyelik odaklanmanın ardından kahramanı dost bir kuleye, üsse, minyona veya tuzağa ışınlar ve ekstra 60% Hareket Hızı kazandırır (3 saniye içerisinde azalır). Odaklanma iptal edilirse veya bozulursa bu büyünün bekleme süresinin 30 saniyesi iade edilir."),
        spell("Pençe", "penje", 35, "Ormana Özel",
            "Hedef orman canavarına veya minyona 750 (+150*Kahraman Seviyesi) Gerçek Hasar verir.",
            passive = "Pasif: Orman canavarlarından gelen kazancı 60% arttırır ve normal orman canavarlarından alınan hasarı 40% azaltır. İlk 5 dakika boyunca minyon ödülleri dost kahramanlarla paylaşılamaz.\nKutsama: Seçilen Ormancı Botu kutsamasını geliştirmek için 5 orman canavarı kes ya da bir o kadar skor veya asist elde et. İlerleme 15 olduktan sonra 10 Fiziksel Saldırı ve Büyü Gücü ile 100 Maksimum Can kazanılır."),
        spell("Fırla", "firla", 75, "Uzun Süreli Hızlandırır",
            "6 saniyeliğine ekstra 50% Hareket Hızı ile Yavaşlatma Etkilerine Karşı Bağışıklık kazandırır."),
        spell("İlham", "ilham", 75, "Temel Saldırıları Geliştirir",
            "5 saniye içinde yapılan sonraki 6 Temel Saldırının Saldırı Hızı 1.5 ile çarpılır ve Saldırı Hızı Limiti 500% değerine yükseltilir.\nBu Temel Saldırılar isabet hâlinde hedefin Hibrit Savunmasının 8 (+1*Kahraman Seviyesi) kadarını yok sayar ve 60(+15% Toplam Fiziksel Saldırı) (+10% Toplam Büyü Gücü) Can yeniler. Can Yenileme etkisi kulelere karşı çalışmaz."),
        spell("Saflaştır", "saflastir", 90, "Zayıflatmaları Kaldırır",
            "Tüm zayıflatmaları kaldırır (Baskılama hariç) ve 1.2 saniyeliğine Kontrol Bağışıklığı ile 15% Hareket Hızı kazandırır."),
        spell("Kalkan", "kalkan", 75, "Koruyucu Kalkan Verir",
            "5 saniyeliğine 750 (+90*Kahraman Seviyesi) kalkan kazandırır."),
        spell("Misilleme", "misilleme", 75, "Hasar Yansıtır",
            "3 saniyeliğine 35% Hasar Azaltma kazandırır ve alınan hasarın 25% kadarını (hasar azaltmadan önce hesaplanır) Büyü Hasarı olarak saldırgana geri yansıtır."),
        spell("Işınlan", "isinlan", 120, "Hareketlilik",
            "Kahramanı sabit bir mesafe uzaklığa ışınlar ve ardından 1 saniyeliğine ekstra 5 (+1*Kahraman Seviyesi) Fiziksel Savunma ve Büyü Direnci kazandırır."),
        spell("Canlandır", "canlandir", 75, "Topluca İyileştirir",
            "Kahramanın altına 4 saniye süren Şifa Kaynağı çağırır ve her 0.4 saniyede bir alandaki dost kahramanların (kendisi de dâhil) Maksimum Canının 2.5% kadarını yeniler. Ayrıca alan içerisindeki dost kahramanların Kalkan ve Can Yenileme etkileri de 20% artar (bu etki birikmez)."),
        spell("Alev Atışı", "alev_atisi", 50, "Saldırı ve Savunma",
            "Hedeflenen yöne Alev Atışı fırlatarak yakındaki rakipleri geriye savurur ve vurulan ilk rakip kahramana veya orman canavarına 200 (+50% Toplam Büyü Gücü)-680 (+170% Toplam Büyü Gücü) Büyü Hasarı verir (uçuş mesafesiyle orantılıdır)."),
        spell("Taşlaştır", "taslastir", 75, "Toplu Kontrol Sağlar",
            "Yakındaki rakiplere 100 (+15*Kahraman Seviyesi) Büyü Hasarı vererek onları 0.8 saniyeliğine taşlaştırır ve Hareket Hızlarını 0.8 saniyeliğine 50% azaltır.")
    )

    val allLanes: List<String> = listOf("Altın", "EXP", "Orta", "Orman", "Dolaşım")
}
