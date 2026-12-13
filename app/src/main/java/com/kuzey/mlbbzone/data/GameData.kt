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

    private fun hero(name: String, role: HeroRole, lanes: List<String>) =
        Hero(name, role, lanes, imageUrl = heroImage(name))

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
        val statLines = "Fiyat: $price altın\n\n" + stats.joinToString("\n")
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
        item("Zarif Taş", "Büyü", "Açıklama eklenecek"),

        // Savunma
        item("Antik Zırh", "Savunma", "Fiziksel saldırıyı azaltır"),
        item("Parlak Zırh", "Savunma", "Büyü hasarını azaltır"),
        item("Azapdar Omuzluğu", "Savunma", "Rakibin saldırı hızını azaltır"),
        item("Vahşi Güç Zırhı", "Savunma", "Saldırı, hız artışı, esneklik"),
        item("Ölümsüzlük", "Savunma", "Diriltir"),
        item("Ayaz", "Savunma", "Şifa etkilerini azaltır"),
        item("Valkür'ün Kalkanı", "Savunma", "Ani büyü hasarını engeller"),
        item("Kâhin", "Savunma", "Şifa etkilerini güçlendirir"),
        item("Gardiyan Miğferi", "Savunma", "Sürekli can yeniler"),
        item("Lanetli Miğfer", "Savunma", "Koridor itmeyi kolaylaştırır"),
        item("Gök Gürültüsü Kemeri", "Savunma", "Tanklar için hasar"),
        item("Kıyamet Kanatları", "Savunma", "Can azalınca güçlendirir"),
        item("Yansıma Zırhı", "Savunma", "Hasar yansıtır"),

        // Hareket
        item("İblis Botu", "Hareket", "Hızlı mana yeniler"),
        item("Sürat Botu", "Hareket", "Yüksek hareket hızı"),
        item("Hız Botu", "Hareket", "Saldırı hızı"),
        item("Efsunlu Bot", "Hareket", "Büyü nüfuzu"),
        item("Sihirli Bot", "Hareket", "BS düşürme"),
        item("Direnç Botu", "Hareket", "Kontrol süresini kısaltır"),
        item("Savaşçı Botu", "Hareket", "Birikebilir fiziksel savunma")
    )

    val allLanes: List<String> = listOf("Altın", "EXP", "Orta", "Orman", "Dolaşım")
}
