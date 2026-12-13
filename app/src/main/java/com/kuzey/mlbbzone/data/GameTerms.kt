package com.kuzey.mlbbzone.data

/** Oyun içi terimlerin tek bir satırı: ad ve açıklama. */
data class GameTerm(val name: String, val description: String)

/** Terim bölümü: başlık (ör. "Nitelik Rehberi") ve o bölümdeki terimler. */
data class GameTermSection(val title: String, val terms: List<GameTerm>)

private fun t(name: String, description: String) = GameTerm(name, description)

private const val UST_KONTROL =
    "Üst Seviyeli Kontrol Etkisi: Rakibin hareket etmesini, Temel Saldırı atmasını ve beceri kullanmasını engeller."
private const val NIHAI_KONTROL =
    "Nihai Seviyeli Kontrol Etkisi: Rakibin hareket etmesini, Temel Saldırı atmasını ve beceri kullanmasını engeller."
private const val GENEL_KONTROL =
    "Genel Kontrol Etkisi: Rakibin hareket etmesini, Temel Saldırı atmasını veya beceri kullanmasını engeller."
private const val UYARLANABILIR_ACIKLAMA_SON =
    "(her ikisi de birbirine eşitse, hangisinin seçileceği kahramanın hasar türüne göre belirlenir.)"

val GAME_TERMS: List<GameTermSection> = listOf(
    GameTermSection(
        "Nitelik Rehberi",
        listOf(
            t("Can Çalma", "Temel Saldırılarla verilen hasara oranla Can yenileme özelliği."),
            t("Beceri Can Çalması", "Becerilerle verilen hasara oranla Can yenileme özelliği."),
            t("Hibrit Can Çalma", "Can Çalma (Temel Saldırılar) + Beceri Can Çalması (Beceriler)."),
            t("Fiziksel Savunma", "Alınan Fiziksel Hasarı azaltan bir özellik."),
            t("Büyü Direnci", "Alınan Büyü Hasarını azaltan bir özellik."),
            t("Fiziksel Zırh Delme", "Rakiplerin Fiziksel Savunmasını azaltan bir özellik."),
            t("Büyü Nüfuzu", "Rakiplerin Büyü Direncini azaltan bir özellik."),
            t("Kritik Şansı", "Temel Saldırıların katlanmış hasar verme ihtimali."),
            t("Kritik Hasar", "Kritik Hasarın Temel Hasara oranı. Varsayılanı %200'dür."),
            t("Bekleme Süresi Düşürme", "Kahraman Becerilerinin bekleme süresini düşüren özellik. Normalde %40 ile sınırlıdır, ancak özel etkilerle bu limit arttırılabilir."),
            t("Esneklik", "Kahramana uygulanan Kitle Kontrol etkilerinin süresini azaltan bir nitelik (Baskılama ve Yerinden Oynatma sürelerini azaltmaz)."),
            t("Şifa Etkisi", "Kahramanın kendinden aldığı İyileştirme ve Kalkan miktarını etkileyen bir özellik. Varsayılanı %100'dür."),
            t("Alınan Şifa", "Kahramanın aldığı Şifa ve Kalkan miktarını etkileyen bir özellik. Varsayılanı %100'dür."),
            t("Enerji Yenileme", "Saniyede Taban Enerji Yenilemesi."),
            t("Mana Yenileme", "Saniye başına temel Mana Yenileme."),
            t("Can Yenileme", "Saniye başına temel Can Yenileme.")
        )
    ),
    GameTermSection(
        "Durum Rehberi",
        listOf(
            t("Silahsızlandırma", "Düşük Seviyeli Kontrol Etkisi: Rakibin Temel Saldırı atmasını engeller. Bu etki becerileri kesintiye uğratmaz."),
            t("Kısıtlama", "Düşük Seviyeli Kontrol Etkisi: Rakibin belirli bir alandan ayrılmasını engeller. Bu etki becerileri kesintiye uğratmaz."),
            t("Kök Salma", "Düşük Seviyeli Kontrol Etkisi: Rakibin Sıçrama veya Atılma becerilerini kullanmasını engeller (bu tür etkilere sahip kilitlenme isteyen Gelişmiş Temel Saldırılar hariç). Bu etki becerileri kesintiye uğratmaz."),
            t("Sabitleme", "Düşük Seviyeli Kontrol Etkisi: Rakibin hareket etmesini ya da Sıçrama veya Atılma becerilerini kullanmasını engeller. Bu etki becerileri kesintiye uğratmaz."),
            t("Sersemletme", "$GENEL_KONTROL Bu etki bazı becerileri kesintiye uğratabilir."),
            t("Susturma", "Genel Kontrol Etkisi: Rakibin beceri veya Savaş Büyüsü kullanmasını engeller (Saflaştır hariç). Bu etki bazı becerileri kesintiye uğratabilir."),
            t("Korkutma", "Genel Kontrol Etkisi: Rakibin Temel Saldırı atmasını ve beceri kullanmasını engeller ve rastgele yönlerde hareket etmesine neden olur. Bu etki bazı becerileri kesintiye uğratabilir."),
            t("Kışkırtma", "Genel Kontrol Etkisi: Rakibi sana karşı Temel Saldırı atmaya zorlayıp seni kovalamasını sağlar ve beceri kullanmasını engeller. Bu etki bazı becerileri kesintiye uğratabilir."),
            t("Dondurma", "$UST_KONTROL Bu etki çok sayıda beceriyi kesintiye uğratabilir."),
            t("Taşlaşma", "$UST_KONTROL Bu etki çok sayıda beceriyi kesintiye uğratabilir."),
            t("Havaya Savurma", "$UST_KONTROL Çok sayıda beceriyi ve Sıçrama veya Atılma etkisini kesintiye uğratabilir."),
            t("Dönüşme", "Üst Seviyeli Kontrol Etkisi: Rakibin beceri kullanmasını ve Temel Saldırı atmasını engeller ve onu bir yaratığa dönüştürür. Bu etki çok sayıda beceriyi kesintiye uğratabilir."),
            t("Baskılama", "$NIHAI_KONTROL Çok sayıda beceriyi ve Sıçrama veya Atılma etkisini bozabilir. Bu etkiden kurtulunamaz."),
            t("Sıçrama", "Engellerin içinden geçebilen hareket yeteneği."),
            t("Hücum", "Engellerin içinden geçemeyen hareket yeteneği."),
            t("Yerinden Oynatma", "Hedefi Yerinden Oynatma: Bazı becerileri, Sıçrama veya Atılma etkilerini kesintiye uğratabilir (Geriye Savurma, Çekme ve Toplama etkileri dâhil ancak bunlarla sınırlı değildir)."),
            t("Çekme", "Hedefi Yerinden Oynatma: Becerileri veya Sıçrama hareketlerini kesintiye uğratmaz."),
            t("Kamuflaj", "Güçlendirme: Kısmi görünmezlik kazandırır ve beceriler tarafından hedef alınamaz hâle getirir."),
            t("Gizlenme", "Güçlendirme: Tam görünmezlik kazandırır ve beceriler tarafından hedef alınamaz hâle getirir."),
            t("Sıyrılma", "Güçlendirme: Rakibin Temel Saldırı hasarına ve etkilerine karşı bağışıklık kazandırır."),
            t("Duvardan Geçme", "Güçlendirme: Engellerin içinden geçebilmeyi sağlar."),
            t("Yavaşlatma Bağışıklığı", "Güçlendirme: Rakibin yavaşlatma etkilerine karşı bağışıklık kazandırır."),
            t("Kontrol Bağışıklığı", "Güçlendirme: Rakibin Kontrol ve Yavaşlatma etkilerine karşı bağışıklık kazandırır (Baskılama hariç)."),
            t("Hasar Bağışıklığı", "Güçlendirme: Rakibin hasarına ve hasar etkilerine karşı bağışıklık kazandırır."),
            t("Ölüm Bağışıklığı", "Güçlendirme: Can 1'in altına düşmez (öldürülemez)."),
            t("Hedef Alınamaz", "Güçlendirme: Rakibin Kontrol ve Hasar etkilerine bağışıklık kazandırır ancak mevcut etkileri veya zamanla alınan hasarları ortadan kaldırmaz."),
            t("Yenilmez", "Güçlendirme: Kontrol Bağışıklığı ile Hasar Bağışıklığı kazandırır ve Hedef Alınamaz hâle getirir."),
            t("Donuk Kare", "Mutlak Düzey Kitle Kontrol: Rakibin hareket etmesini, Temel Saldırı atmasını ve beceri kullanmasını engeller ancak becerileri, Sıçrama veya Atılma etkilerini bozmaz. Bu etkiden kurtulunamaz.")
        )
    ),
    GameTermSection(
        "Genel Terimler",
        listOf(
            t("Hibrit Saldırı", "Fiziksel Saldırı + Büyü Gücü."),
            t("Hibrit Savunma", "Fiziksel Savunma + Büyü Direnci."),
            t("Hibrit Nüfuz", "Fiziksel Zırh Delme + Büyü Nüfuzu."),
            t("Hibrit Yenileme", "Can + Mana Yenileme."),
            t("Hibrit Can Çalma", "Can Çalma (Temel Saldırılar) + Beceri Can Çalması (Beceriler)."),
            t("Uyarlanabilir Saldırı", "Kahramanın ekstra Fiziksel Saldırısı ekstra Büyü Gücünden daha yüksekse, özellik kısmında yazan miktar kadar Fiziksel Saldırıyı arttırır. Kahramanın ekstra Büyü Gücü ekstra Fiziksel Saldırısından daha yüksekse, özellik kısmında yazan miktar kadar Büyü Gücünü arttırır. $UYARLANABILIR_ACIKLAMA_SON"),
            t("Uyarlanabilir Nüfuz", "Kahramanın ekstra Fiziksel Saldırısı ekstra Büyü Gücünden daha yüksekse, özellik kısmında yazan miktar kadar Fiziksel Zırh Delmeyi arttırır. Kahramanın ekstra Büyü Gücü ekstra Fiziksel Saldırısından daha yüksekse, özellik kısmında yazan miktar kadar Büyü Nüfuzunu arttırır. $UYARLANABILIR_ACIKLAMA_SON"),
            t("Uyarlanabilir Hasar", "Kahramanın ekstra Fiziksel Saldırısı ekstra Büyü Gücünden daha yüksekse, özellik kısmında yazan miktar kadar Fiziksel Hasarı arttırır. Kahramanın ekstra Büyü Gücü ekstra Fiziksel Saldırısından daha yüksekse, özellik kısmında yazan miktar kadar Büyü Hasarını arttırır. $UYARLANABILIR_ACIKLAMA_SON"),
            t("Baskın", "Dolaşarak rakibe pusu atmaya denir."),
            t("Kaplumbağa", "Savaş alanının benzersiz bir canavarı. Bu canavarı kesen kahramanlar özel bir Güçlendirme ile Altın kazanır."),
            t("Lord", "Savaş alanının benzersiz bir canavarı. Bu canavarı kesen kahramanlar Altın kazanır ve rakibin üssüne saldırması için Lord'u yardıma çağırır."),
            t("Amblem", "Savaş alanındaki kahramanların özelliklerini arttırabilen özel bir eşya."),
            t("Savaş Büyüsü", "Kahramanlar, savaşta kendi becerilerine ek olarak Savaş Büyüleri de kullanabilir."),
            t("Özellik Dönüştürmesi", "Kahramanın bir özelliğini azaltarak başka bir özelliğini arttırmasına denir."),
            t("Canavar Güçlendirmesi", "Kahramanlar belirli orman canavarlarını keserek özel bir Güçlendirme kazanır."),
            t("Seçim Aşaması", "Epik ligine ulaşıldığında Seçim Aşaması açılır. Seçim Aşaması'nda, oyuncuların kahraman havuzundaki kahramanları sıra sıra yasaklaması ve seçmesi gerekir."),
            t("Geçersiz Maç", "Seçim Aşamalı maçlarda bir oyuncu ilk üç dakikanın tamamında AFK kalırsa, aynı takımdaki diğer oyuncular erkenden teslim olmayı seçebilir ve bunun sonucunda maç geçersiz sayılır. AFK kalan oyuncu ve onunla birlikte giren oyuncular ceza alırken, diğer oyuncular hiçbir şey kaybetmez.")
        )
    )
)
